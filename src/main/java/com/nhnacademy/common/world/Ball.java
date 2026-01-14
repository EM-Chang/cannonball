package com.nhnacademy.common.world;

import com.nhnacademy.common.geometry.Point;
import lombok.Getter;

@Getter
public class Ball {
    private Point center; // Immutable -> Do not try to change x/y inside.
    private double radius;

    public Ball(Point center, double radius) {
        setCenter(center);
        setRadius(radius);
    }

    public Ball(double x, double y, double radius) {
        // Convenience constructor for center coordinates
        this(new Point(x, y), radius);
    }

    public void moveTo(Point newCenter) {
        setCenter(newCenter);
    }

    public boolean contains(Point p) {
        if (p == null) {
            throw new IllegalArgumentException("point must not be null");
        }
        double distance = center.distanceTo(p);
        return distance <= radius;
    }

    public boolean contains(double x, double y) {
        return contains(new Point(x, y));
    }

    public boolean isColliding(Ball other) {
        if (other == null) {
            return false;
        }
        double distance = center.distanceTo(other.getCenter());
        return distance < (this.radius + other.radius);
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

    public void setCenter(Point center) {
        if (center == null) {
            throw new IllegalArgumentException("center must not be null");
        }
        this.center = center;
    }
}
