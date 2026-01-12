package com.nhnacademy.cannongame;

import com.nhnacademy.common.Ball;
import com.nhnacademy.common.Point;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import lombok.Getter;
import lombok.Setter;

public class PaintableBall extends Ball {
    @Getter
    private Color color;

    public PaintableBall(Point center, double radius, Color color) {
        super(center, radius);
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
        this.color = color;
    }

    public PaintableBall(double x, double y, double radius, Color color) {
        super(new Point(x, y), radius);
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
        this.color = color;

    }

    public PaintableBall(Point center, double radius) {
        super(center, radius);
        this.color = Color.RED; // Default Color RED
    }

    public PaintableBall(double x, double y, double radius) {
        super(x, y, radius);
        this.color = Color.RED; // Default Color RED
    }

    public void setColor(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
        this.color = color;
    }

    public void draw(GraphicsContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        double radius = getRadius();
        double diameter = radius * 2;
        double left = getCenter().getX() - radius;
        double top = getCenter().getY() - radius;

        gc.setFill(color);
        gc.setStroke(Color.BLACK);
        // Oval is inscribed (내접된다: tangent to all sides) in the bounding box
        // starting at (left, top).
        gc.fillOval(left, top, diameter, diameter);
        gc.strokeOval(left, top, diameter, diameter);
    }
}
