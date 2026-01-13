package com.nhnacademy.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Vector2DTest {
    @Test
    void constructor_storesComponents() {
        Vector2D vector = new Vector2D(2, 3);

        assertEquals(2, vector.getX());
        assertEquals(3, vector.getY());
    }

    @Test
    void defaultConstructor_createsZeroVector() {
        Vector2D vector = new Vector2D();

        assertEquals(0, vector.getX());
        assertEquals(0, vector.getY());
    }

    @Test
    void add_returnsExpectedSum() {
        Vector2D result = new Vector2D(2, 3).add(new Vector2D(1, 4));

        assertEquals(3, result.getX());
        assertEquals(7, result.getY());
    }

    @Test
    void subtract_returnsExpectedDifference() {
        Vector2D result = new Vector2D(5, 8).subtract(new Vector2D(2, 3));

        assertEquals(3, result.getX());
        assertEquals(5, result.getY());
    }

    @Test
    void multiply_returnsExpectedProduct() {
        Vector2D result = new Vector2D(3, 4).multiply(2);

        assertEquals(6, result.getX());
        assertEquals(8, result.getY());
    }

    @Test
    void magnitude_returnsExpectedLength() {
        assertEquals(5, new Vector2D(3, 4).magnitude(), 1e-9);
    }

    @Test
    void normalize_returnsUnitVector() {
        Vector2D normalized = new Vector2D(3, 4).normalize();

        assertEquals(1, normalized.magnitude(), 1e-9);
    }

    @Test
    void normalize_zeroVectorReturnsZeroVector() {
        Vector2D normalized = new Vector2D(0, 0).normalize();

        assertEquals(0, normalized.getX());
        assertEquals(0, normalized.getY());
    }

    @Test
    void dot_returnsExpectedValue() {
        assertEquals(10, new Vector2D(3, 4).dot(new Vector2D(2, 1)));
    }

    @Test
    void operations_doNotMutateOriginalVector() {
        Vector2D original = new Vector2D(3, 4);
        original.add(new Vector2D(1, 1));
        original.subtract(new Vector2D(1, 1));
        original.multiply(2);
        original.normalize();

        assertEquals(3, original.getX());
        assertEquals(4, original.getY());
    }
}
