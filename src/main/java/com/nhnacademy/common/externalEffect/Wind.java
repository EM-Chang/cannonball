package com.nhnacademy.common.externalEffect;

import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.Ball;

public class Wind implements Force {
    private static final double AIR_DENSITY = 1.2;
    private static final double DRAG_COEFFICIENT_SPHERE = 0.47;
    private static final double NOISE_SCALE = 0.3;

    private Vector2D windVelocity;
    private double strength;
    private final NoiseGenerator noise;
    private double time;

    public Wind(Vector2D windVelocity, double strength, NoiseGenerator noise) {
        if (windVelocity == null) {
            throw new IllegalArgumentException("windVelocity must not be null");
        }
        if (noise == null) {
            throw new IllegalArgumentException("noise must not be null");
        }
        this.windVelocity = windVelocity;
        this.strength = strength;
        this.noise = noise;
    }

    public Wind(Vector2D windVelocity, double strength) {
        this(windVelocity, strength, new NoiseGenerator());
    }

    public void setDirection(Vector2D direction) {
        if (direction == null) {
            throw new IllegalArgumentException("direction must not be null");
        }
        double magnitude = windVelocity.magnitude();
        Vector2D dir = direction.normalize();
        windVelocity = dir.multiply(magnitude);
    }

    public void setStrength(double strength) {
        this.strength = strength;
    }

    public Vector2D getWindVelocity() {
        return windVelocity;
    }

    public void setWindVelocity(Vector2D windVelocity) {
        if (windVelocity == null) {
            throw new IllegalArgumentException("windVelocity must not be null");
        }
        this.windVelocity = windVelocity;
    }

    @Override
    public void apply(PhysicsObject obj, double deltaTime) {
        if (obj == null) {
            throw new IllegalArgumentException("obj must not be null");
        }
        time += deltaTime;
        double noiseFactor = 1.0 + (noise.getValue(time) * NOISE_SCALE);
        Vector2D relativeVelocity = windVelocity.subtract(obj.getVelocity());
        double speed = relativeVelocity.magnitude();
        if (speed == 0) {
            return;
        }
        double area = getCrossSectionArea(obj);
        double drag = 0.5 * AIR_DENSITY * area * DRAG_COEFFICIENT_SPHERE * speed * speed;
        Vector2D direction = relativeVelocity.normalize();
        Vector2D force = direction.multiply(drag * strength * noiseFactor);
        obj.applyForce(force);
    }

    private double getCrossSectionArea(PhysicsObject obj) {
        if (obj instanceof Ball) {
            Ball ball = (Ball) obj;
            double radius = ball.getRadius();
            return Math.PI * radius * radius;
        }
        return 1.0;
    }
}
