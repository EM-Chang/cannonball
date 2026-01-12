package com.nhnacademy.common;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Ball {
    @Setter
    private Point center; // Immutable -> Do not try to change x/y inside.
    private double radius;

    public Ball(Point center, double radius) {
        if (center == null) {
            throw new IllegalArgumentException("center must not be null");
        }
        this.center = center;
        setRadius(radius);
    }

    public Ball(double x, double y, double radius) {
        // Convenience constructor for center coordinates
        this(new Point(x, y), radius);
    }

    public void moveTo(Point newCenter) {
        if (newCenter == null) {
            throw new IllegalArgumentException("center must not be null");
        }
        this.center = newCenter; // replace Point
    }

    public boolean contains(Point p) {
        double distance = center.distanceTo(p);
        return distance <= radius;
    }

    public boolean contains(double x, double y) {
        return contains(new Point(x, y));
    }

    public double getArea() {
        return Math.PI * Math.pow(radius, 2); // pi*r^2
    }

    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("radius must be > 0");
        }
        this.radius = radius;
    }
}
