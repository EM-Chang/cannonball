package com.nhnacademy.common.world.Balls;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Paintable;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.CircleBounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import javafx.scene.paint.Color;
import lombok.Getter;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;

@Getter
public class Ball implements Paintable, Movable, Collidable {
    private Point center; // Immutable -> Do not try to change x/y inside.
    private double radius;
    private Vector2D velocity = Vector2D.zero();
    private Color color = Color.RED;
    private CollisionAction collisionAction = CollisionAction.BOUNCE;
    private boolean destroyed;

    public Ball(Point center, double radius) {
        setCenter(center);
        setRadius(radius);
    }

    public Ball(double x, double y, double radius) {
        // Convenience constructor for center coordinates
        this(new Point(x, y), radius);
    }

    public double getX() {
        return center.getX();
    }

    public double getY() {
        return center.getY();
    }

    public void moveTo(Point newCenter) {
        setCenter(newCenter);
    }

    public void setPosition(double x, double y) {
        setCenter(new Point(x, y));
    }

    public boolean contains(Point p) {
        if (p == null) {
            throw new IllegalArgumentException("point must not be null");
        }
        double distance = center.distanceTo(p);
        return distance <= radius;
    }

    public boolean contains(double x, double y) {
        return contains(new Point(x, y));
    }

    public boolean isColliding(Ball other) {
        if (other == null) {
            return false;
        }
        double distance = center.distanceTo(other.getCenter());
        return distance < (this.radius + other.radius);
    }

    public boolean collidesWith(com.nhnacademy.common.behaviorcontracts.worldcontracts.Boundable other) {
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
        return getBounds().intersects(other.getBounds());
    }

    public double getArea() {
        return Math.PI * Math.pow(radius, 2); // pi*r^2
    }

    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("radius must be > 0");
        }
        this.radius = radius;
    }

    public void setCenter(Point center) {
        if (center == null) {
            throw new IllegalArgumentException("center must not be null");
        }
        this.center = center;
    }

    protected void setColor(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
        this.color = color;
    }

    @Override
    public void move(double deltaTime) {
        double newX = center.getX() + (velocity.getX() * deltaTime);
        double newY = center.getY() + (velocity.getY() * deltaTime);
        moveTo(new Point(newX, newY));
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
        return new CircleBounds(center, radius);
    }

    @Override
    public void handleCollision(Collidable other) {
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
        switch (collisionAction) {
            case BOUNCE:
                velocity = velocity.multiply(-1);
                break;
            case DESTROY:
                destroyed = true;
                break;
            case STOP:
                velocity = Vector2D.zero();
                break;
            case PASS:
                // 아무것도 하지 않음
                break;
            case CUSTOM:
                // 하위 클래스에서 구현
                break;
            default:
                // no-op
                break;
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

    @Override
    public void paint(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        gc.setFill(color);
        gc.fillOval(center.getX() - radius, center.getY() - radius,
                radius * 2, radius * 2);
    }
}

/*
 * Class Ball에 대한 설명
 * 
 */