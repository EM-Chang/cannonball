package com.nhnacademy.common.world;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import javafx.scene.paint.Color;

public class MovableBall extends PaintableBall {
    private Vector2D velocity;

    public MovableBall(Point center, double radius) {
        super(center, radius);
        this.velocity = new Vector2D(0, 0);
    }

    public MovableBall(Point center, double radius, Color color) {
        super(center, radius, color);
        this.velocity = new Vector2D(0, 0);
    }

    public MovableBall(Point center, double radius, Color color, Vector2D velocity) {
        super(center, radius, color);
        setVelocity(velocity);
    }

    public Vector2D getVelocity() {
        return velocity;
    }

    public void setVelocity(Vector2D velocity) {
        validateVelocityNotNull(velocity);
        this.velocity = velocity;
    }

    public void move(double deltaTime) {
        // Move by velocity scaled by the elapsed time.
        double newX = getCenter().getX() + (velocity.getX() * deltaTime);
        double newY = getCenter().getY() + (velocity.getY() * deltaTime);
        setCenter(new Point(newX, newY));
    }

    public void move() {
        // Default step assumes 60 FPS.
        move(1.0 / 60.0);
    }

    private void validateVelocityNotNull(Vector2D velocity) {
        if (velocity == null) {
            throw new IllegalArgumentException("velocity must not be null");
        }
    }
}
