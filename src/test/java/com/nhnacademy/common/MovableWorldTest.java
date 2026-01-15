package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.MovableBall;
import com.nhnacademy.common.world.MovableWorld;
import com.nhnacademy.common.world.World;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MovableWorldTest {
    @Test
    void isInstanceOfWorld_returnsTrue() {
        MovableWorld world = new MovableWorld(100, 100);

        assertTrue(world instanceof World);
    }

    @Test
    void constructor_storesValues() {
        MovableWorld world = new MovableWorld(120, 80);

        assertEquals(120, world.getWidth());
        assertEquals(80, world.getHeight());
    }

    @Test
    void add_increasesBallCount() {
        MovableWorld world = new MovableWorld(100, 100);
        MovableBall ball = new MovableBall(new Point(50, 50), 10);

        world.add(ball);

        assertEquals(1, world.getBallCount());
    }

    @Test
    void update_movesMovableBall() {
        MovableWorld world = new MovableWorld(200, 200);
        MovableBall ball = new MovableBall(new Point(10, 10), 5);
        ball.setVelocity(new Vector2D(20, 30));
        world.add(ball);

        world.update(0.5);

        assertEquals(20, ball.getCenter().getX());
        assertEquals(25, ball.getCenter().getY());
    }

    @Test
    void update_movesMultipleMovableBalls() {
        MovableWorld world = new MovableWorld(200, 200);
        MovableBall ballA = new MovableBall(new Point(10, 10), 5);
        MovableBall ballB = new MovableBall(new Point(50, 50), 5);
        ballA.setVelocity(new Vector2D(10, 0));
        ballB.setVelocity(new Vector2D(0, -20));
        world.add(ballA);
        world.add(ballB);

        world.update(1.0);

        assertEquals(20, ballA.getCenter().getX());
        assertEquals(10, ballA.getCenter().getY());
        assertEquals(50, ballB.getCenter().getX());
        assertEquals(30, ballB.getCenter().getY());
    }

    @Test
    void update_doesNotMoveStaticBall() {
        MovableWorld world = new MovableWorld(200, 200);
        Ball staticBall = new Ball(new Point(30, 30), 5);
        world.add(staticBall);
        double beforeX = staticBall.getCenter().getX();
        double beforeY = staticBall.getCenter().getY();

        world.update(1.0);

        assertEquals(beforeX, staticBall.getCenter().getX());
        assertEquals(beforeY, staticBall.getCenter().getY());
    }

    @Test
    void parentMethods_work() {
        MovableWorld world = new MovableWorld(200, 200);
        MovableBall ball = new MovableBall(new Point(20, 20), 5);
        world.add(ball);

        assertEquals(1, world.getBallCount());

        world.remove(ball);

        assertEquals(0, world.getBallCount());
        assertEquals(0, world.getBalls().size());
    }
}
