package com.nhnacademy.common;

import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.World;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WorldTest {
    @Test
    void constructor_storesValues() {
        World world = new World(100, 80);

        assertEquals(100, world.getWidth());
        assertEquals(80, world.getHeight());
    }

    @Test
    void constructor_rejectsZeroOrNegativeSize() {
        assertThrows(IllegalArgumentException.class, () -> new World(0, 10));
        assertThrows(IllegalArgumentException.class, () -> new World(10, 0));
        assertThrows(IllegalArgumentException.class, () -> new World(-1, 10));
        assertThrows(IllegalArgumentException.class, () -> new World(10, -1));
    }

    @Test
    void add_increasesBallCount() {
        World world = new World(100, 100);
        Ball ball = new Ball(50, 50, 10);

        world.add(ball);

        assertEquals(1, world.getBallCount());
    }

    @Test
    void add_rejectsNull() {
        World world = new World(100, 100);

        assertThrows(IllegalArgumentException.class, () -> world.add(null));
    }

    @Test
    void add_rejectsOutOfBoundsBall() {
        World world = new World(100, 100);
        Ball ball = new Ball(95, 50, 10);

        assertThrows(IllegalArgumentException.class, () -> world.add(ball));
    }

    @Test
    void remove_decreasesBallCount() {
        World world = new World(100, 100);
        Ball ball = new Ball(50, 50, 10);
        world.add(ball);

        world.remove(ball);

        assertEquals(0, world.getBallCount());
    }

    @Test
    void remove_rejectsMissingBall() {
        World world = new World(100, 100);
        Ball ball = new Ball(50, 50, 10);

        assertThrows(NoSuchElementException.class, () -> world.remove(ball));
    }

    @Test
    void clear_removesAllBalls() {
        World world = new World(100, 100);
        world.add(new Ball(20, 20, 5));
        world.add(new Ball(50, 50, 5));

        world.clear();

        assertEquals(0, world.getBallCount());
    }

    @Test
    void getBalls_returnsDefensiveCopy() {
        World world = new World(100, 100);
        world.add(new Ball(50, 50, 10));

        List<Ball> balls = world.getBalls();
        balls.add(new Ball(10, 10, 5));

        assertEquals(1, world.getBallCount());
    }

    @Test
    void add_acceptsInBoundsBall() {
        World world = new World(100, 100);
        Ball ball = new Ball(50, 50, 10);

        world.add(ball);

        assertEquals(1, world.getBallCount());
    }

    @Test
    void add_acceptsBoundaryTouchingBall() {
        World world = new World(100, 100);
        Ball ball = new Ball(10, 10, 10);

        world.add(ball);

        assertEquals(1, world.getBallCount());
    }
}
