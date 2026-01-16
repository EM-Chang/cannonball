package com.nhnacademy.common;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.Balls.Ball;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MovableTest {

    @Test
    void ball_implementsMovable() {
        Ball ball = new Ball(new Point(0, 0), 5);

        assertTrue(ball instanceof Movable);
    }

    @Test
    void velocity_setAndGet() {
        Ball ball = new Ball(new Point(0, 0), 5);
        Vector2D velocity = new Vector2D(10, -3);

        ball.setVelocity(velocity);

        assertEquals(10, ball.getVelocity().getX());
        assertEquals(-3, ball.getVelocity().getY());
    }

    @Test
    void move_updatesPosition() {
        Ball ball = new Ball(new Point(1, 2), 5);
        ball.setVelocity(new Vector2D(4, -2));

        ball.move(0.5);

        assertEquals(3, ball.getCenter().getX(), 1e-9);
        assertEquals(1, ball.getCenter().getY(), 1e-9);
    }
}
