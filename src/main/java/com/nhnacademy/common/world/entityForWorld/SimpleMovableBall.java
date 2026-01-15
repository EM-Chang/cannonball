package com.nhnacademy.common.world.entityForWorld;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;

public class SimpleMovableBall extends AbstractBall {
    private Vector2D velocity;

    public SimpleMovableBall(Point center, double radius) {
        this(center, radius, new Vector2D(0, 0));
    }

    public SimpleMovableBall(Point center, double radius, Vector2D velocity) {
        super(center, radius);
        setVelocity(velocity);
    }

    @Override
    protected void performUpdate(double deltaTime) {
        Point center = getCenter();
        double newX = center.getX() + (velocity.getX() * deltaTime);
        double newY = center.getY() + (velocity.getY() * deltaTime);
        moveTo(new Point(newX, newY));
    }

    public void setVelocity(Vector2D velocity) {
        if (velocity == null) {
            throw new IllegalArgumentException("velocity must not be null");
        }
        this.velocity = velocity;
    }

    public Vector2D getVelocity() {
        return velocity;
    }
}
