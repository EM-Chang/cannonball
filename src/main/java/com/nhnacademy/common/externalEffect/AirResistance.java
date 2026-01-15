package com.nhnacademy.common.externalEffect;

import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.Ball;

public class AirResistance implements Force {
    private static final double AIR_DENSITY = 1.2;

    private double dragCoefficient;

    public AirResistance(double dragCoefficient) {
        setDragCoefficient(dragCoefficient);
    }

    public void setDragCoefficient(double dragCoefficient) {
        if (dragCoefficient < 0) {
            throw new IllegalArgumentException("dragCoefficient must be >= 0");
        }
        this.dragCoefficient = dragCoefficient;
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
        double area = getCrossSectionArea(obj);
        double dragMagnitude = 0.5 * AIR_DENSITY * area * dragCoefficient * speed * speed;
        Vector2D dragDirection = velocity.normalize().multiply(-1);
        Vector2D drag = dragDirection.multiply(dragMagnitude);
        obj.applyForce(drag);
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
