package com.nhnacademy.common.externalEffect;

import com.nhnacademy.common.geometry.Vector2D;

public class Friction implements Force {
    private final double staticCoefficient;
    private final double kineticCoefficient;
    private final double threshold;

    public Friction(double staticCoefficient, double kineticCoefficient, double threshold) {
        if (staticCoefficient < 0 || kineticCoefficient < 0) {
            throw new IllegalArgumentException("coefficients must be >= 0");
        }
        if (threshold < 0) {
            throw new IllegalArgumentException("threshold must be >= 0");
        }
        this.staticCoefficient = staticCoefficient;
        this.kineticCoefficient = kineticCoefficient;
        this.threshold = threshold;
    }

    @Override
    public void apply(PhysicsObject obj, double deltaTime) {
        if (obj == null) {
            throw new IllegalArgumentException("obj must not be null");
        }
        Vector2D velocity = obj.getVelocity();
        double speed = velocity.magnitude();
        if (speed == 0) {
            return;
        }
        double normal = obj.getMass() * 9.81;
        double coefficient = (speed < threshold) ? staticCoefficient : kineticCoefficient;
        double frictionMagnitude = coefficient * normal;
        Vector2D frictionDirection = velocity.normalize().multiply(-1);
        Vector2D friction = frictionDirection.multiply(frictionMagnitude);
        obj.applyForce(friction);
    }
}
