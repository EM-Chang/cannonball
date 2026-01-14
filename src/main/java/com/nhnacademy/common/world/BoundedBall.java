package com.nhnacademy.common.world;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.physics.CollisionDetector;
import javafx.scene.paint.Color;

public class BoundedBall extends MovableBall {
    private double boundaryMinX;
    private double boundaryMinY;
    private double boundaryMaxX;
    private double boundaryMaxY;

    public BoundedBall(Point center, double radius, Color color, int worldWidth, int worldHeight) {
        super(center, radius, color);
        setDefaultBounds();
        setBounds(0, 0, worldWidth, worldHeight);
    }

    public BoundedBall(Point center, double radius, int worldWidth, int worldHeight) {
        this(center, radius, Color.RED, worldWidth, worldHeight);
    }

    public BoundedBall(Point center, double radius, Color color) {
        super(center, radius, color);
        setDefaultBounds();
    }

    public BoundedBall(Point center, double radius) {
        this(center, radius, Color.RED);
    }

    // To set the playable area (walls).
    public void setBounds(double boundaryMinX, double boundaryMinY, double boundaryMaxX, double boundaryMaxY) {
        if (boundaryMaxX <= boundaryMinX || boundaryMaxY <= boundaryMinY) {
            throw new IllegalArgumentException("max bounds must be greater than min bounds");
        }
        double radius = getRadius();
        if ((boundaryMaxX - boundaryMinX) < radius * 2 || (boundaryMaxY - boundaryMinY) < radius * 2) {
            throw new IllegalArgumentException("bounds width/height must be at least 2x radius");
        }
        this.boundaryMinX = boundaryMinX;
        this.boundaryMinY = boundaryMinY;
        this.boundaryMaxX = boundaryMaxX;
        this.boundaryMaxY = boundaryMaxY;
    }

    @Override
    public void move(double deltaTime) {
        // Advance position by velocity, clamp to bounds, and reflect velocity on collisions.
        Vector2D velocity = getVelocity();
        double nextCenterX = getCenter().getX() + (velocity.getX() * deltaTime);
        double nextCenterY = getCenter().getY() + (velocity.getY() * deltaTime);
        setCenter(new Point(nextCenterX, nextCenterY));
        for (int i = 0; i < 2; i++) {
            CollisionDetector.WallCollision collision =
                    CollisionDetector.checkWallCollision(this,
                            boundaryMinX, boundaryMinY, boundaryMaxX, boundaryMaxY);
            if (collision == null) {
                break;
            }
            CollisionDetector.resolveWallCollision(this, collision);
        }
    }

    private void setDefaultBounds() {
        this.boundaryMinX = 0;
        this.boundaryMinY = 0;
        this.boundaryMaxX = Double.MAX_VALUE;
        this.boundaryMaxY = Double.MAX_VALUE;
    }
}
