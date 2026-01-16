package com.nhnacademy.common.world.Balls;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Boundable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javafx.scene.paint.Color;

public class Projectile extends PhysicsBall {
    private static final double DEFAULT_RADIUS = 8.0;
    private static final int MAX_TRAIL = 100;
    private static final int SCATTER_COUNT = 5;

    private final List<Point> trajectory = new ArrayList<>();
    private final Random random = new Random();
    private final ProjectileType type;
    private final List<Projectile> spawned = new ArrayList<>();
    private boolean hasExploded = false;

    private Double boundsWidth;
    private Double boundsHeight;

    public enum ProjectileType {
        NORMAL(Color.WHITE, 1.0, 50, 0.6),
        HEAVY(Color.GRAY, 2.0, 70, 0.4),
        EXPLOSIVE(Color.RED, 1.0, 100, 0.6),
        SCATTER(Color.BLUE, 0.8, 30, 0.5),
        BOUNCY(Color.GREEN, 1.0, 40, 0.9);

        private final Color color;
        private final double massMultiplier;
        private final double explosionRadius;
        private final double restitution;

        ProjectileType(Color color, double massMultiplier, double explosionRadius, double restitution) {
            this.color = color;
            this.massMultiplier = massMultiplier;
            this.explosionRadius = explosionRadius;
            this.restitution = restitution;
        }

        public Color getColor() {
            return color;
        }

        public double getMassMultiplier() {
            return massMultiplier;
        }

        public double getExplosionRadius() {
            return explosionRadius;
        }

        public double getRestitution() {
            return restitution;
        }
    }

    public Projectile(Point center, Vector2D velocity, ProjectileType type) {
        super(center, DEFAULT_RADIUS, resolveRestitution(type));
        this.type = requireType(type);
        setColor(this.type.getColor());
        setVelocity(requireVelocity(velocity));
    }

    public Projectile(double x, double y, Vector2D velocity, ProjectileType type) {
        this(new Point(x, y), velocity, type);
    }

    private static ProjectileType requireType(ProjectileType type) {
        if (type == null) {
            throw new IllegalArgumentException("type must not be null");
        }
        return type;
    }

    private static double resolveRestitution(ProjectileType type) {
        return requireType(type).getRestitution();
    }

    private static Vector2D requireVelocity(Vector2D velocity) {
        if (velocity == null) {
            throw new IllegalArgumentException("velocity must not be null");
        }
        return velocity;
    }

    public ProjectileType getType() {
        return type;
    }

    public boolean hasExploded() {
        return hasExploded;
    }

    public void setBounds(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("bounds must be > 0");
        }
        this.boundsWidth = width;
        this.boundsHeight = height;
    }

    @Override
    public double getMass() {
        return super.getMass() * type.getMassMultiplier();
    }

    @Override
    public void update(double deltaTime) {
        if (hasExploded) {
            return;
        }
        super.update(deltaTime);
        trajectory.add(getCenter());
        if (trajectory.size() > MAX_TRAIL) {
            trajectory.remove(0);
        }
        if (boundsWidth != null && boundsHeight != null) {
            if (isOutOfBounds()) {
                hasExploded = true;
            }
        }
    }

    public void paint(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        drawTrail(gc);
        if (hasExploded) {
            drawExplosion(gc);
        } else {
            drawBody(gc);
        }
    }

    @Override
    public void handleCollision(Collidable other) {
        if (hasExploded) {
            return;
        }
        if (type == ProjectileType.BOUNCY && other instanceof Boundable) {
            Bounds bounds = ((Boundable) other).getBounds();
            double bottom = getCenter().getY() + getRadius();
            if (getVelocity().getY() > 0 && bottom > bounds.getMinY()) {
                double newY = bounds.getMinY() - getRadius();
                moveTo(new Point(getCenter().getX(), newY));
                double newVy = -getVelocity().getY() * type.getRestitution();
                setVelocity(new Vector2D(getVelocity().getX(), newVy));
                return;
            }
        }

        if (type == ProjectileType.SCATTER) {
            spawned.addAll(scatter());
        }
        explode();
    }

    public void explode() {
        hasExploded = true;
    }

    public List<Projectile> getSpawnedProjectiles() {
        List<Projectile> result = new ArrayList<>(spawned);
        spawned.clear();
        return result;
    }

    public List<Projectile> scatter() {
        List<Projectile> result = new ArrayList<>();
        for (int i = 0; i < SCATTER_COUNT; i++) {
            double angle = Math.toRadians(-90 + (random.nextDouble() * 180));
            double speed = 200 + (random.nextDouble() * 100);
            Vector2D velocity = new Vector2D(Math.cos(angle), Math.sin(angle)).multiply(speed);
            Projectile fragment = new Projectile(getCenter(), velocity, ProjectileType.NORMAL);
            result.add(fragment);
        }
        return result;
    }

    private void drawTrail(RenderContext gc) {
        if (trajectory.size() < 2) {
            return;
        }
        Color trailColor = type.getColor().deriveColor(0, 1, 1, 0.4);
        gc.setStroke(trailColor);
        for (int i = 1; i < trajectory.size(); i++) {
            Point a = trajectory.get(i - 1);
            Point b = trajectory.get(i);
            gc.strokeLine(a.getX(), a.getY(), b.getX(), b.getY());
        }
    }

    private void drawBody(RenderContext gc) {
        Point center = getCenter();
        double radius = getRadius();
        gc.setFill(type.getColor());
        gc.fillOval(center.getX() - radius, center.getY() - radius, radius * 2, radius * 2);
    }

    private void drawExplosion(RenderContext gc) {
        Point center = getCenter();
        double radius = type.getExplosionRadius();
        gc.setFill(type.getColor().deriveColor(0, 1, 1, 0.5));
        gc.fillOval(center.getX() - radius, center.getY() - radius, radius * 2, radius * 2);
    }

    private boolean isOutOfBounds() {
        double x = getCenter().getX();
        double y = getCenter().getY();
        return x < -getRadius() || y < -getRadius()
                || x > boundsWidth + getRadius()
                || y > boundsHeight + getRadius();
    }
}
