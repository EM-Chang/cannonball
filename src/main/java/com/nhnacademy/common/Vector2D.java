package com.nhnacademy.common;

import lombok.Getter;

public class Vector2D {
    @Getter
    private double x;
    @Getter
    private double y;

    public Vector2D() {
        this(0, 0);
    }

    public Vector2D(double x, double y) {
        setX(x);
        setY(y);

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

    public double magnitude() {
        // Returns the vector length (Euclidean norm).
        return Math.sqrt((this.x * this.x) + (this.y * this.y));
    }

    public Vector2D normalize() {
        // Return the vector with same diriection but the lenth is 1.
        double length = magnitude();
        if (length == 0) {
            return new Vector2D(0, 0);
        }
        return new Vector2D(this.x / length, this.y / length);
    }

    public double dot(Vector2D other) {
        // Purpose: measure alignment (projection) between two vectors.
        validateOtherNotNull(other);
        return (this.x * other.x) + (this.y * other.y);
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
}
