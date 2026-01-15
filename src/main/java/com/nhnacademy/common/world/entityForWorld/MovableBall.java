package com.nhnacademy.common.world.entityForWorld;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import javafx.scene.paint.Color;

public class MovableBall extends PaintableBall {
    public MovableBall(Point center, double radius) {
        this(center, radius, Color.RED, Vector2D.zero());
    }

    public MovableBall(Point center, double radius, Color color) {
        this(center, radius, color, Vector2D.zero());
    }

    public MovableBall(Point center, double radius, Color color, Vector2D velocity) {
        super(center, radius, color);
        setVelocity(velocity);
    }

    public void move(double deltaTime) {
        // Move by velocity scaled by the elapsed time.
        Vector2D velocity = getVelocity();
        double newX = getCenter().getX() + (velocity.getX() * deltaTime);
        double newY = getCenter().getY() + (velocity.getY() * deltaTime);
        setCenter(new Point(newX, newY));
    }

    public void move() {
        // Default step assumes 60 FPS.
        move(1.0 / 60.0);
    }
}
