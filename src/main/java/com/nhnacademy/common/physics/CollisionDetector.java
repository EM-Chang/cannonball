package com.nhnacademy.common.physics;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.BoundedBall;
public final class CollisionDetector {
    public enum Wall {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM
    }

    public static final class WallCollision {
        private final Wall wall;
        private final double penetration;

        public WallCollision(Wall wall, double penetration) {
            if (wall == null) {
                throw new IllegalArgumentException("wall must not be null");
            }
            if (penetration <= 0) {
                throw new IllegalArgumentException("penetration must be > 0");
            }
            this.wall = wall;
            this.penetration = penetration;
        }

        public Wall getWall() {
            return wall;
        }

        public double getPenetration() {
            return penetration;
        }
    }

    private CollisionDetector() {
    }

    public static WallCollision checkWallCollision(BoundedBall ball,
                                                   double boundaryMinX,
                                                   double boundaryMinY,
                                                   double boundaryMaxX,
                                                   double boundaryMaxY) {
        if (ball == null) {
            throw new IllegalArgumentException("ball must not be null");
        }
        if (boundaryMaxX <= boundaryMinX || boundaryMaxY <= boundaryMinY) {
            throw new IllegalArgumentException("max bounds must be greater than min bounds");
        }
        double radius = ball.getRadius();
        Point center = ball.getCenter();
        double left = center.getX() - radius;
        double right = center.getX() + radius;
        double top = center.getY() - radius;
        double bottom = center.getY() + radius;

        if (left < boundaryMinX) {
            return new WallCollision(Wall.LEFT, boundaryMinX - left);
        }
        if (right > boundaryMaxX) {
            return new WallCollision(Wall.RIGHT, right - boundaryMaxX);
        }
        if (top < boundaryMinY) {
            return new WallCollision(Wall.TOP, boundaryMinY - top);
        }
        if (bottom > boundaryMaxY) {
            return new WallCollision(Wall.BOTTOM, bottom - boundaryMaxY);
        }
        return null;
    }

    public static void resolveWallCollision(BoundedBall ball, WallCollision collision) {
        if (ball == null) {
            throw new IllegalArgumentException("ball must not be null");
        }
        if (collision == null) {
            throw new IllegalArgumentException("collision must not be null");
        }
        Point center = ball.getCenter();
        Vector2D velocity = ball.getVelocity();
        double x = center.getX();
        double y = center.getY();
        double vx = velocity.getX();
        double vy = velocity.getY();

        switch (collision.getWall()) {
            case LEFT -> {
                x += collision.getPenetration();
                vx = -vx;
            }
            case RIGHT -> {
                x -= collision.getPenetration();
                vx = -vx;
            }
            case TOP -> {
                y += collision.getPenetration();
                vy = -vy;
            }
            case BOTTOM -> {
                y -= collision.getPenetration();
                vy = -vy;
            }
            default -> throw new IllegalStateException("unexpected wall: " + collision.getWall());
        }

        ball.moveTo(new Point(x, y));
        ball.setVelocity(new Vector2D(vx, vy));
    }
}
