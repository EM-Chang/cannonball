package com.nhnacademy.common.geometry;

public class CircleBounds extends Bounds {
    private final double centerX;
    private final double centerY;
    private final double radius;

    public CircleBounds(Point center, double radius) {
        if (center == null) {
            throw new IllegalArgumentException("center must not be null");
        }
        this.centerX = center.getX();
        this.centerY = center.getY();
        if (radius <= 0) {
            throw new IllegalArgumentException("radius must be > 0");
        }
        this.radius = radius;
    }

    public CircleBounds(double centerX, double centerY, double radius) {
        this(new Point(centerX, centerY), radius);
    }

    @Override
    public double getMinX() {
        return centerX - radius;
    }

    @Override
    public double getMinY() {
        return centerY - radius;
    }

    @Override
    public double getMaxX() {
        return centerX + radius;
    }

    @Override
    public double getMaxY() {
        return centerY + radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}
