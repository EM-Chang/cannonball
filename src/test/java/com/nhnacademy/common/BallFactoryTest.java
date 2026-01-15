package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.RectangleBounds;
import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.factory.BallFactory;
import com.nhnacademy.common.world.entityForWorld.BoundedBall;
import com.nhnacademy.common.world.factory.BoundedBallFactory;
import com.nhnacademy.common.world.factory.SimpleBallFactory;
import com.nhnacademy.common.world.entityForWorld.SimpleMovableBall;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BallFactoryTest {

    @Test
    void simpleBallFactory_createsSimpleMovableBall() {
        BallFactory factory = new SimpleBallFactory();

        Ball ball = factory.createBall(new Point(0, 0), 5);

        assertInstanceOf(SimpleMovableBall.class, ball);
    }

    @Test
    void boundedBallFactory_createsBoundedBall() {
        BallFactory factory = new BoundedBallFactory();

        Ball ball = factory.createBall(new Point(0, 0), 5);

        assertInstanceOf(BoundedBall.class, ball);
    }

    @Test
    void createRandomBalls_returnsExpectedCountAndRange() {
        BallFactory factory = new SimpleBallFactory();
        Bounds area = new RectangleBounds(0, 0, 100, 100);

        List<Ball> balls = factory.createRandomBalls(5, area);

        assertEquals(5, balls.size());
        for (Ball ball : balls) {
            Point center = ball.getCenter();
            assertTrue(center.getX() >= area.getMinX());
            assertTrue(center.getX() <= area.getMaxX());
            assertTrue(center.getY() >= area.getMinY());
            assertTrue(center.getY() <= area.getMaxY());
        }
    }

    @Test
    void polymorphism_allowsMultipleFactories() {
        BallFactory[] factories = {
                new SimpleBallFactory(),
                new BoundedBallFactory()
        };

        Ball ballA = factories[0].createBall(10, 10, 3);
        Ball ballB = factories[1].createBall(20, 20, 4);

        assertInstanceOf(SimpleMovableBall.class, ballA);
        assertInstanceOf(BoundedBall.class, ballB);
    }
}
