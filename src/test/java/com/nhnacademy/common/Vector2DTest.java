package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Vector2D;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Vector2DTest {
    private static final double TOLERANCE = 1e-9;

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
    void divide_returnsExpectedQuotient() {
        Vector2D result = new Vector2D(10, -4).divide(2);

        assertEquals(5, result.getX());
        assertEquals(-2, result.getY());
    }

    @Test
    void divide_rejectsZeroScalar() {
        assertThrows(IllegalArgumentException.class, () -> new Vector2D(1, 1).divide(0));
    }

    @Test
    void magnitude_returnsExpectedLength() {
        assertEquals(5, new Vector2D(3, 4).magnitude(), TOLERANCE);
    }

    @Test
    void normalize_returnsUnitVector() {
        Vector2D normalized = new Vector2D(3, 4).normalize();

        assertEquals(1, normalized.magnitude(), TOLERANCE);
    }

    @Test
    void normalize_zeroVectorReturnsZeroVector() {
        Vector2D normalized = new Vector2D(0, 0).normalize();

        assertEquals(0, normalized.getX());
        assertEquals(0, normalized.getY());
    }

    @Test
    void angle_returnsExpectedRadians() {
        assertEquals(0, new Vector2D(1, 0).angle(), TOLERANCE);
        assertEquals(Math.PI / 2, new Vector2D(0, 1).angle(), TOLERANCE);
    }

    @Test
    void dot_returnsExpectedValue() {
        assertEquals(10, new Vector2D(3, 4).dot(new Vector2D(2, 1)));
    }

    @Test
    void cross_returnsExpectedValue() {
        assertEquals(-2, new Vector2D(1, 2).cross(new Vector2D(3, 4)));
    }

    @Test
    void rotate_turnsBy90And180Degrees() {
        Vector2D v = new Vector2D(1, 0);

        Vector2D rotated90 = v.rotate(Math.PI / 2);
        assertEquals(0, rotated90.getX(), TOLERANCE);
        assertEquals(1, rotated90.getY(), TOLERANCE);

        Vector2D rotated180 = v.rotate(Math.PI);
        assertEquals(-1, rotated180.getX(), TOLERANCE);
        assertEquals(0, rotated180.getY(), TOLERANCE);
    }

    @Test
    void fromPolar_createsExpectedVector() {
        Vector2D vector = Vector2D.fromPolar(5, 0);
        assertEquals(5, vector.getX(), TOLERANCE);
        assertEquals(0, vector.getY(), TOLERANCE);

        Vector2D vectorQuarterTurn = Vector2D.fromPolar(2, Math.PI / 2);
        assertEquals(0, vectorQuarterTurn.getX(), TOLERANCE);
        assertEquals(2, vectorQuarterTurn.getY(), TOLERANCE);
    }

    @Test
    void operations_doNotMutateOriginalVector() {
        Vector2D original = new Vector2D(3, 4);
        original.add(new Vector2D(1, 1));
        original.subtract(new Vector2D(1, 1));
        original.multiply(2);
        original.normalize();
        original.divide(2);
        original.rotate(Math.PI / 2);

        assertEquals(3, original.getX());
        assertEquals(4, original.getY());
    }
}
