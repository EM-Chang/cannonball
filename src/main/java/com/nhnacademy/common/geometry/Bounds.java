package com.nhnacademy.common.geometry;

/* # Bounds and the Subclasses
Relating boundary, not the visual shape itself,
'abstract class Bounds' defines the common API for the shapes(subcleasses).
*/
public abstract class Bounds {

    public abstract double getMinX();

    public abstract double getMinY();

    public abstract double getMaxX();

    public abstract double getMaxY();

    public double getWidth() {
        return getMaxX() - getMinX();
    }

    public double getHeight() {
        return getMaxY() - getMinY();
    }

    public double getCenterX() {
        return getMinX() + (getWidth() / 2.0);
    }

    public double getCenterY() {
        return getMinY() + (getHeight() / 2.0);
    }

    public double getArea() {
        return getWidth() * getHeight();
    }

    public boolean contains(Point point) {
        if (point == null) {
            throw new IllegalArgumentException("point must not be null");
        }
        double x = point.getX();
        double y = point.getY();
        return x >= getMinX() && x <= getMaxX()
                && y >= getMinY() && y <= getMaxY();
    }

    public boolean contains(double x, double y) {
        return x >= getMinX() && x <= getMaxX()
                && y >= getMinY() && y <= getMaxY();
    }

    public boolean contains(Bounds other) {
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
        return other.getMinX() >= getMinX()
                && other.getMaxX() <= getMaxX()
                && other.getMinY() >= getMinY()
                && other.getMaxY() <= getMaxY();
    }

    // intersets(...) calc basing min/max X/Y.
    // it means that we need shape-specific @override to be more pricise

    public boolean intersects(Bounds other) {
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
        return getMinX() <= other.getMaxX() && getMaxX() >= other.getMinX()
                && getMinY() <= other.getMaxY() && getMaxY() >= other.getMinY();
    }
}
