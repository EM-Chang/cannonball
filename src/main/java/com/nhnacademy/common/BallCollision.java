package com.nhnacademy.common;

public final class BallCollision {
    private BallCollision() {
    }

    public static boolean areColliding(Ball ball1, Ball ball2) {
        if (ball1 == null || ball2 == null) {
            throw new IllegalArgumentException("balls must not be null");
        }
        double distance = ball1.getCenter().distanceTo(ball2.getCenter());
        return distance < (ball1.getRadius() + ball2.getRadius());
    }

    public static void resolveElasticCollision(MovableBall ball1, MovableBall ball2) {
        if (ball1 == null || ball2 == null) {
            throw new IllegalArgumentException("balls must not be null");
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
            return;
        }

        double m1 = ball1.getRadius();
        double m2 = ball2.getRadius();
        double impulse = (2 * velocityAlongNormal) / (m1 + m2);

        Vector2D v1After = v1.add(normal.multiply(impulse * m2));
        Vector2D v2After = v2.subtract(normal.multiply(impulse * m1));
        ball1.setVelocity(v1After);
        ball2.setVelocity(v2After);
    }

    public static void separateBalls(Ball ball1, Ball ball2) {
        if (ball1 == null || ball2 == null) {
            throw new IllegalArgumentException("balls must not be null");
        }
        Point p1 = ball1.getCenter();
        Point p2 = ball2.getCenter();
        Vector2D delta = p2.subtract(p1);
        double distance = delta.magnitude();
        if (distance == 0) {
            delta = new Vector2D(1, 0);
            distance = 1;
        }

        double overlap = (ball1.getRadius() + ball2.getRadius()) - distance;
        if (overlap <= 0) {
            return;
        }

        Vector2D normal = delta.multiply(1.0 / distance);
        Vector2D correction = normal.multiply(overlap / 2.0);
        ball1.moveTo(p1.add(correction.multiply(-1)));
        ball2.moveTo(p2.add(correction));
    }
}
