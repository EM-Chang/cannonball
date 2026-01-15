package com.nhnacademy.common.externalEffect;

import com.nhnacademy.common.geometry.Vector2D;

public class Gravity implements Force {
    private double gravity;
    private final Vector2D direction;

    public Gravity(double gravity, Vector2D direction) {
        if (direction == null) {
            throw new IllegalArgumentException("direction must not be null");
        }
        this.gravity = gravity;
        this.direction = direction;
    }

    @Override
    public void apply(PhysicsObject obj, double deltaTime) {
        if (obj == null) {
            throw new IllegalArgumentException("obj must not be null");
        }
        Vector2D dir = direction.normalize();
        Vector2D force = dir.multiply(gravity * obj.getMass());
        obj.applyForce(force);
    }

    public double getGravity() {
        return gravity;
    }

    public void setGravity(double gravity) {
        if (gravity < 0) {
            throw new IllegalArgumentException("gravity must be >= 0");
        }
        this.gravity = gravity;
    }
}
