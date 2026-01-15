package com.nhnacademy.common;

import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.PaintableBall;
import com.nhnacademy.common.geometry.Point;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PaintableBallTest {
    @Test
    void isInstanceOfBall_returnsTrue() {
        // PaintableBall should be a Ball
        PaintableBall ball = new PaintableBall(new Point(0, 0), 5, Color.BLUE);

        assertTrue(ball instanceof Ball);
    }

    @Test
    void constructor_storesValues() {
        // Constructor should store center, radius, and color
        Point center = new Point(2, 3);
        PaintableBall ball = new PaintableBall(center, 4, Color.GREEN);

        assertEquals(2, ball.getCenter().getX());
        assertEquals(3, ball.getCenter().getY());
        assertEquals(4, ball.getRadius());
        assertEquals(Color.GREEN, ball.getColor());
    }

    @Test
    void defaultColor_isRed() {
        // Default color should be RED when not provided
        PaintableBall ball = new PaintableBall(new Point(1, 1), 3);

        assertEquals(Color.RED, ball.getColor());
    }

    @Test
    void constructor_rejectsNullColor() {
        // Null color should be rejected
        assertThrows(IllegalArgumentException.class,
                () -> new PaintableBall(new Point(0, 0), 5, null));
    }

    @Test
    void setColor_updatesValue() {
        // setColor should update the color
        PaintableBall ball = new PaintableBall(new Point(0, 0), 5);

        ball.setColor(Color.YELLOW);

        assertEquals(Color.YELLOW, ball.getColor());
    }

    @Test
    void setColor_rejectsNull() {
        // setColor should reject null
        PaintableBall ball = new PaintableBall(new Point(0, 0), 5);

        assertThrows(IllegalArgumentException.class, () -> ball.setColor(null));
    }

    @Test
    void parentMethods_work() {
        // Inherited methods should work
        PaintableBall ball = new PaintableBall(new Point(0, 0), 5);

        assertNotNull(ball.getCenter());
        assertEquals(5, ball.getRadius());
        assertTrue(ball.contains(0, 0));

        ball.moveTo(new Point(10, 0));

        assertFalse(ball.contains(0, 0));
        assertTrue(ball.contains(10, 0));
    }
}
