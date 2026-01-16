package com.nhnacademy.common.studyLab;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Paintable;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.RectangleBounds;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import javafx.scene.paint.Color;

public class Triangle implements Paintable, Movable, Collidable {
    private Point p1;
    private Point p2;
    private Point p3;
    private Vector2D velocity;
    private Color color;
    private CollisionAction collisionAction;

    public Triangle(Point p1, Point p2, Point p3, Vector2D velocity, Color color,
                    CollisionAction collisionAction) {
        setPoints(p1, p2, p3);
        setVelocity(velocity);
        setColor(color);
        setCollisionAction(collisionAction);
    }

    public Triangle(Point p1, Point p2, Point p3) {
        this(p1, p2, p3, Vector2D.zero(), Color.GRAY, CollisionAction.BOUNCE);
    }

    public Point getCenter() {
        double cx = (p1.getX() + p2.getX() + p3.getX()) / 3;
        double cy = (p1.getY() + p2.getY() + p3.getY()) / 3;
        return new Point(cx, cy);
    }

    @Override
    public void paint(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        gc.setFill(color);
        gc.fillPolygon(
                new double[]{p1.getX(), p2.getX(), p3.getX()},
                new double[]{p1.getY(), p2.getY(), p3.getY()},
                3
        );
    }

    @Override
    public void move(double deltaTime) {
        Vector2D delta = velocity.multiply(deltaTime);
        p1 = p1.add(delta);
        p2 = p2.add(delta);
        p3 = p3.add(delta);
    }

    @Override
    public Vector2D getVelocity() {
        return velocity;
    }

    @Override
    public void setVelocity(Vector2D velocity) {
        if (velocity == null) {
            throw new IllegalArgumentException("velocity must not be null");
        }
        this.velocity = velocity;
    }

    @Override
    public Bounds getBounds() {
        double minX = Math.min(p1.getX(), Math.min(p2.getX(), p3.getX()));
        double minY = Math.min(p1.getY(), Math.min(p2.getY(), p3.getY()));
        double maxX = Math.max(p1.getX(), Math.max(p2.getX(), p3.getX()));
        double maxY = Math.max(p1.getY(), Math.max(p2.getY(), p3.getY()));
        return new RectangleBounds(minX, minY, maxX - minX, maxY - minY);
    }

    @Override
    public void handleCollision(Collidable other) {
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
        switch (collisionAction) {
            case BOUNCE -> velocity = velocity.multiply(-1);
            case STOP -> velocity = Vector2D.zero();
            case DESTROY, PASS, CUSTOM -> {
                // no-op
            }
            default -> {
                // no-op
            }
        }
    }

    @Override
    public CollisionAction getCollisionAction() {
        return collisionAction;
    }

    @Override
    public void setCollisionAction(CollisionAction action) {
        if (action == null) {
            throw new IllegalArgumentException("collisionAction must not be null");
        }
        this.collisionAction = action;
    }

    public void setColor(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
        this.color = color;
    }

    public void setPoints(Point p1, Point p2, Point p3) {
        if (p1 == null || p2 == null || p3 == null) {
            throw new IllegalArgumentException("points must not be null");
        }
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }
}
