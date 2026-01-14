package com.nhnacademy.common.geometry;

public class RectangleBounds extends Bounds {
    private final double minX;
    private final double minY;
    private final double width;
    private final double height;

    public RectangleBounds(double minX, double minY, double width, double height) {
        if (width <= 0) {
            throw new IllegalArgumentException("width must be > 0");
        }
        if (height <= 0) {
            throw new IllegalArgumentException("height must be > 0");
        }
        this.minX = minX;
        this.minY = minY;
        this.width = width;
        this.height = height;
    }

    public double getX() {
        return minX;
    }

    public double getY() {
        return minY;
    }

    @Override
    public double getMinX() {
        return minX;
    }

    @Override
    public double getMinY() {
        return minY;
    }

    @Override
    public double getMaxX() {
        return minX + width;
    }

    @Override
    public double getMaxY() {
        return minY + height;
    }
}
