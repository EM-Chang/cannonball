package com.nhnacademy.games.MovableWorldMVP;

import com.nhnacademy.common.world.entityForWorld.MovableBall;
import com.nhnacademy.common.world.MovableWorld;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import java.util.Random;
import javafx.scene.paint.Color;

public class BallSpawner {
    private final int worldWidth;
    private final int worldHeight;
    private final double minRadius;
    private final double maxRadius;
    private final double launchSpeed;
    private final Random random = new Random();
    private final MovableWorld world;
    private final TrailVisualizer trailRenderer;

    public BallSpawner(int worldWidth,
                       int worldHeight,
                       double minRadius,
                       double maxRadius,
                       double launchSpeed,
                       MovableWorld world,
                       TrailVisualizer trailRenderer) {
        if (maxRadius <= 0) {
            throw new IllegalArgumentException("maxRadius must be > 0");
        }
        if (minRadius <= 0) {
            throw new IllegalArgumentException("minRadius must be > 0");
        }
        if (maxRadius < minRadius) {
            throw new IllegalArgumentException("maxRadius must be >= minRadius");
        }
        if (maxRadius * 2 > worldWidth || maxRadius * 2 > worldHeight) {
            throw new IllegalArgumentException("maxRadius must fit within world bounds");
        }
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
        this.minRadius = minRadius;
        this.maxRadius = maxRadius;
        this.launchSpeed = launchSpeed;
        this.world = world;
        this.trailRenderer = trailRenderer;
    }

    public void createMovingBalls(int count) {
        for (int i = 0; i < count; i++) {
            double radius = randomRadius();
            double x = randomX(radius);
            double y = randomY(radius);
            Color color = randomColor();
            MovableBall ball = new MovableBall(new Point(x, y), radius, color);

            double velocityX = random.nextDouble(-100, 100);
            double velocityY = random.nextDouble(-100, 100);
            ball.setVelocity(new Vector2D(velocityX, velocityY));

            world.add(ball);
            trailRenderer.addRecord(ball);
        }
    }

    public boolean spawnFromCenterToward(double x, double y) {
        double radius = randomRadius();
        Color color = randomColor();
        Point origin = new Point(worldWidth / 2.0, worldHeight / 2.0);
        MovableBall ball = new MovableBall(origin, radius, color);
        Vector2D direction = new Point(x, y).subtract(origin).normalize();
        ball.setVelocity(direction.multiply(launchSpeed));

        try {
            world.add(ball);
            trailRenderer.addRecord(ball);
            return true;
        } catch (IllegalArgumentException ignored) {
            return false;
        }
    }

    private double randomRadius() {
        return minRadius + random.nextDouble() * (maxRadius - minRadius);
    }

    private double randomX(double radius) {
        return radius + random.nextDouble() * (worldWidth - (radius * 2));
    }

    private double randomY(double radius) {
        return radius + random.nextDouble() * (worldHeight - (radius * 2));
    }

    private Color randomColor() {
        return Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

}
