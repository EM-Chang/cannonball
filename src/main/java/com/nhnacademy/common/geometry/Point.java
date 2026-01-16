package com.nhnacademy.common.geometry;

import lombok.Getter;

// Immutable class like Point forces the changes to be explicit

@Getter
public class Point {
    private final double x;
    private final double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanceTo(Point other) {
        double dx = other.x - this.x;
        double dy = other.y - this.y;
        return Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
    }

    public Point add(Vector2D vector) {
        return new Point(x + vector.getX(), y + vector.getY());
    }

    public Vector2D subtract(Point other) {
        return new Vector2D(x - other.x, y - other.y);
    }
}
