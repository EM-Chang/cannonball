package com.nhnacademy.common.studyLab;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.internalPhysics.Material;
import com.nhnacademy.common.world.Balls.PhysicsBall;

public class ElasticCollision {
    private ElasticCollision() {
    }

    public static void resolveCollision(PhysicsBall ball1, Material material1,
                                        PhysicsBall ball2, Material material2) {
        if (ball1 == null || ball2 == null) {
            throw new IllegalArgumentException("balls must not be null");
        }
        if (material1 == null || material2 == null) {
            throw new IllegalArgumentException("materials must not be null");
        }

        Point p1 = ball1.getCenter();
        Point p2 = ball2.getCenter();
        Vector2D delta = p2.subtract(p1);
        double distance = delta.magnitude();
        if (distance == 0) {
            delta = new Vector2D(1, 0);
            distance = 1;
        }
        Vector2D normal = delta.multiply(1.0 / distance);

        Vector2D v1 = ball1.getVelocity();
        Vector2D v2 = ball2.getVelocity();
        Vector2D relativeVelocity = v2.subtract(v1);
        double velocityAlongNormal = relativeVelocity.dot(normal);
        if (velocityAlongNormal >= 0) {
            resolveOverlap(ball1, ball2, normal, distance);
            return;
        }

        double restitution = (material1.getRestitution() + material2.getRestitution()) / 2.0;
        double impulse = -(1 + restitution) * velocityAlongNormal
                / ((1.0 / ball1.getMass()) + (1.0 / ball2.getMass()));

        Vector2D impulseVector = normal.multiply(impulse);
        ball1.setVelocity(v1.subtract(impulseVector.multiply(1.0 / ball1.getMass())));
        ball2.setVelocity(v2.add(impulseVector.multiply(1.0 / ball2.getMass())));

        resolveOverlap(ball1, ball2, normal, distance);
    }

    private static void resolveOverlap(PhysicsBall ball1, PhysicsBall ball2,
                                       Vector2D normal, double distance) {
        double overlap = (ball1.getRadius() + ball2.getRadius()) - distance;
        if (overlap <= 0) {
            return;
        }
        Vector2D correction = normal.multiply(overlap / 2.0);
        Point p1 = ball1.getCenter();
        Point p2 = ball2.getCenter();
        ball1.moveTo(p1.add(correction.multiply(-1)));
        ball2.moveTo(p2.add(correction));
    }
}
