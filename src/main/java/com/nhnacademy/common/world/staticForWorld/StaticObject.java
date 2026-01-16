package com.nhnacademy.common.world.staticForWorld;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Boundable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Paintable;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.RectangleBounds;
import javafx.scene.paint.Color;

public abstract class StaticObject implements Paintable, Boundable {
    protected double x;
    protected double y;
    protected double width;
    protected double height;
    protected Color color;

    protected StaticObject(double x, double y, double width, double height, Color color) {
        this(new Point(x, y), width, height, color);
    }

    protected StaticObject(Point position, double width, double height, Color color) {
        validateInputs(position, width, height, color);
        this.x = position.getX();
        this.y = position.getY();
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public Color getColor() {
        return color;
    }

    @Override
    public Bounds getBounds() {
        return new RectangleBounds(x, y, width, height);
    }

    private void validateInputs(Point position, double width, double height, Color color) {
        if (position == null) {
            throw new IllegalArgumentException("position must not be null");
        }
        if (width <= 0) {
            throw new IllegalArgumentException("width must be > 0");
        }
        if (height <= 0) {
            throw new IllegalArgumentException("height must be > 0");
        }
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
    }
}
