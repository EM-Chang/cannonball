package com.nhnacademy.common.world.Balls;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import javafx.scene.paint.Color;
import lombok.Getter;

public class PaintableBall extends Ball {
    @Getter
    private Color color;

    public PaintableBall(Point center, double radius, Color color) {
        super(center, radius);
        setColor(color);
    }

    public PaintableBall(double x, double y, double radius, Color color) {
        this(new Point(x, y), radius, color);
    }

    public PaintableBall(Point center, double radius) {
        this(center, radius, Color.RED);
    }

    public PaintableBall(double x, double y, double radius) {
        this(new Point(x, y), radius, Color.RED);
    }

    public void setColor(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
        this.color = color;
    }

    public void draw(RenderContext gc) {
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

    @Override
    public void paint(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        draw(gc);
    }
}
