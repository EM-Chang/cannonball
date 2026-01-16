package com.nhnacademy.common.internalPhysics;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.Balls.BoundedBall;
public final class ToWallCollision {
    public enum Wall {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM
    }

    public record WallCollision(Wall wall, double penetration) {
        public WallCollision {
            if (wall == null) {
                throw new IllegalArgumentException("wall must not be null");
            }
            if (penetration <= 0) {
                throw new IllegalArgumentException("penetration must be > 0");
            }
        }
    }

    private ToWallCollision() {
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

    public static void resolveWallCollision(BoundedBall ball, WallCollision wallCollision) {
        if (ball == null) {
            throw new IllegalArgumentException("ball must not be null");
        }
        if (wallCollision == null) {
            throw new IllegalArgumentException("wallCollision must not be null");
        }
        Point center = ball.getCenter();
        Vector2D velocity = ball.getVelocity();
        double x = center.getX();
        double y = center.getY();
        double vx = velocity.getX();
        double vy = velocity.getY();

        switch (wallCollision.wall()) {
            case LEFT -> {
                x += wallCollision.penetration();
                vx = -vx;
            }
            case RIGHT -> {
                x -= wallCollision.penetration();
                vx = -vx;
            }
            case TOP -> {
                y += wallCollision.penetration();
                vy = -vy;
            }
            case BOTTOM -> {
                y -= wallCollision.penetration();
                vy = -vy;
            }
            default -> throw new IllegalStateException("unexpected wall: " + wallCollision.wall());
        }

        ball.moveTo(new Point(x, y));
        ball.setVelocity(new Vector2D(vx, vy));
    }
}
