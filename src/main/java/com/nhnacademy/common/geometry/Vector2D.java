package com.nhnacademy.common.geometry;

public class Vector2D extends Vector {
    private double x;
    private double y;

    public Vector2D() {
        this(0, 0);
    }

    public Vector2D(double x, double y) {
        setX(x);
        setY(y);
    }

    @Override
    public double getAxisValue(int index) {
        return switch (index) {
            case 0 -> x;
            case 1 -> y;
            default -> throw new IndexOutOfBoundsException("index must be 0 or 1");
        };
    }

    @Override
    public int getDimension() {
        return 2;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Vector2D add(Vector2D other) {
        validateOtherNotNull(other);
        return new Vector2D(this.x + other.x, this.y + other.y);
    }

    public Vector2D subtract(Vector2D other) {
        validateOtherNotNull(other);
        return new Vector2D(this.x - other.x, this.y - other.y);
    }

    public Vector2D multiply(double scalar) {
        return new Vector2D(this.x * scalar, this.y * scalar);
    }

    public Vector2D divide(double scalar) {
        if (scalar == 0) {
            throw new IllegalArgumentException("scalar must not be 0");
        }
        return new Vector2D(this.x / scalar, this.y / scalar);
    }

    @Override
    public Vector2D normalize() {
        double length = magnitude();
        if (length == 0) {
            return zero();
        }
        return new Vector2D(this.x / length, this.y / length);
    }

    public double dot(Vector2D other) {
        validateOtherNotNull(other);
        return (this.x * other.x) + (this.y * other.y);
    }

    public double angle() {
        return Math.atan2(y, x);

        /*
         * 180° = π 라디안
         * 90° = π/2 라디안
         * 360° = 2π 라디안
         */

    }

    public Vector2D rotate(double angle) {
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        return new Vector2D((x * cos) - (y * sin), (x * sin) + (y * cos));
    }

    public double cross(Vector2D other) {
        validateOtherNotNull(other);
        return (this.x * other.y) - (this.y * other.x);
    }

    public double distance(Vector2D other) {
        validateOtherNotNull(other);
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt((dx * dx) + (dy * dy));
    }

    public Vector2D project(Vector2D other) {
        validateOtherNotNull(other);
        double denominator = other.dot(other);
        if (denominator == 0) {
            throw new IllegalArgumentException("other must not be zero vector");
        }
        double scalar = dot(other) / denominator;
        return other.multiply(scalar);
    }

    public static Vector2D fromPolar(double magnitude, double angle) {
        return new Vector2D(magnitude * Math.cos(angle), magnitude * Math.sin(angle));
    }

    public static Vector2D zero() {
        return new Vector2D(0, 0);
    }

    public static Vector2D unitX() {
        return new Vector2D(1, 0);
    }

    public static Vector2D unitY() {
        return new Vector2D(0, 1);
    }

    private void validateOtherNotNull(Vector2D other) {
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vector2D)) {
            return false;
        }
        Vector2D other = (Vector2D) obj;
        return Double.compare(x, other.x) == 0 && Double.compare(y, other.y) == 0;
    }

    @Override
    public int hashCode() { // to improve search speed
        long xBits = Double.doubleToLongBits(x);
        long yBits = Double.doubleToLongBits(y);
        int result = (int) (xBits ^ (xBits >>> 32));
        result = 31 * result + (int) (yBits ^ (yBits >>> 32));
        return result;
    }

    @Override
    public String toString() {
        return "Vector2D{x=" + x + ", y=" + y + "}";
    }
}
