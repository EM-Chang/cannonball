package com.nhnacademy.common.externalEffect;

import com.nhnacademy.common.geometry.Vector2D;

public class SurfaceFriction implements Force {
    private double staticCoefficient;
    private double kineticCoefficient;
    private final double threshold;

    public SurfaceFriction(double staticCoefficient, double kineticCoefficient, double threshold) {
        setStaticCoefficient(staticCoefficient);
        setKineticCoefficient(kineticCoefficient);
        if (threshold < 0) {
            throw new IllegalArgumentException("threshold must be >= 0");
        }
        this.threshold = threshold;
    }

    public void setStaticCoefficient(double staticCoefficient) {
        if (staticCoefficient < 0) {
            throw new IllegalArgumentException("staticCoefficient must be >= 0");
        }
        this.staticCoefficient = staticCoefficient;
    }

    public void setKineticCoefficient(double kineticCoefficient) {
        if (kineticCoefficient < 0) {
            throw new IllegalArgumentException("kineticCoefficient must be >= 0");
        }
        this.kineticCoefficient = kineticCoefficient;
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
