package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.world.entityForWorld.Ball;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BallTest {
    @Test
    void constructor_storesValues() {
        // Constructor should store center and radius as-is
        Ball ball = assertDoesNotThrow(() -> new Ball(new Point(10, 20), 5));

        assertEquals(10, ball.getCenter().getX());
        assertEquals(20, ball.getCenter().getY());
        assertEquals(5, ball.getRadius());
    }

    @Test
    void convenienceConstructor_createsPoint() {
        // Convenience constructor should build center point correctly
        Ball ball = assertDoesNotThrow(() -> new Ball(3, 4, 7));

        assertEquals(3, ball.getCenter().getX());
        assertEquals(4, ball.getCenter().getY());
        assertEquals(7, ball.getRadius());
    }

    @Test
    void radiusValidation_rejectsZeroOrNegative() {
        // Radius must be strictly positive
        assertThrows(IllegalArgumentException.class, () -> new Ball(new Point(0, 0), 0));
        assertThrows(IllegalArgumentException.class, () -> new Ball(new Point(0, 0), -5));
    }

    @Test
    void constructor_rejectsNullCenter() {
        // Null center should be rejected
        assertThrows(IllegalArgumentException.class, () -> new Ball((Point) null, 5));
    }

    @Test
    void moveTo_updatesCenter() {
        // moveTo(...) should update the center point
        Ball ball = new Ball(new Point(0, 0), 5);

        ball.moveTo(new Point(10, -3));

        assertEquals(10, ball.getCenter().getX());
        assertEquals(-3, ball.getCenter().getY());
    }

    @Test
    void moveTo_rejectsNull() {
        // moveTo(...) should reject null
        Ball ball = new Ball(new Point(0, 0), 5);

        assertThrows(IllegalArgumentException.class, () -> ball.moveTo(null));
    }

    @Test
    void contains_returnsTrueForInsidePoint() {
        // Inside point should be contained
        Ball ball = new Ball(new Point(0, 0), 5);

        assertTrue(ball.contains(new Point(3, 4)));
    }

    @Test
    void contains_returnsFalseForOutsidePoint() {
        // contains(...) should retrun False for outside point.
        Ball ball = new Ball(new Point(0, 0), 5);

        assertFalse(ball.contains(new Point(6, 0)));
    }

    @Test
    void contains_returnsTrueForBoundaryPoint() {
        // contains(...) should return true for boundary point
        Ball ball = new Ball(new Point(0, 0), 5);

        assertTrue(ball.contains(5, 0));
    }

    @Test
    void getArea_returnsExpectedValue() {
        // Area should match pi * r^2
        Ball ball = new Ball(new Point(0, 0), 2);

        assertEquals(Math.PI * 4, ball.getArea());
    }
}
