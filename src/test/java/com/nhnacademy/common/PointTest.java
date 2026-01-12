package com.nhnacademy.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PointTest {
    @Test
    void constructorSetsCoordinates() {
        Point point = assertDoesNotThrow(() -> new Point(3.5, -7.2));

        assertEquals(3.5, point.getX());
        assertEquals(-7.2, point.getY());
    }

    @Test
    void gettersReturnValues() {
        Point point = new Point(1.25, 4.5);

        assertEquals(1.25, point.getX());
        assertEquals(4.5, point.getY());
    }

    @Test
    void distanceToReturnsExpectedValue() {
        Point origin = new Point(0.0, 0.0);
        Point point = new Point(3.0, 4.0);

        assertEquals(5.0, origin.distanceTo(point));
    }
}
