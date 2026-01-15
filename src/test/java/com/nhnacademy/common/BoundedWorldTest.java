package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.BoundedBall;
import com.nhnacademy.common.world.BoundedWorld;
import com.nhnacademy.common.world.entityForWorld.MovableBall;
import com.nhnacademy.common.world.MovableWorld;
import com.nhnacademy.common.world.World;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BoundedWorldTest {
    private static final double EPS = 1e-6;

    @Test
    void constructor_storesWorldSize() {
        BoundedWorld world = new BoundedWorld(800, 600);

        assertEquals(800, world.getWidth());
        assertEquals(600, world.getHeight());
    }

    @Test
    void add_boundedBall_setsBounds() {
        BoundedWorld world = new BoundedWorld(800, 600);
        BoundedBall ball = new BoundedBall(new Point(100, 100), 20, Color.RED);

        world.add(ball);

        ball.setVelocity(new Vector2D(0, 0));
        ball.move(0.0);
        ball.moveTo(new Point(10, 100));
        ball.setVelocity(new Vector2D(-50, 0));
        ball.move(0.1);
        assertTrue(ball.getVelocity().getX() > 0);
    }

    @Test
    void update_leftWallCollision_reflectsAndClamps() {
        BoundedWorld world = new BoundedWorld(800, 600);
        BoundedBall ball = new BoundedBall(new Point(10, 100), 10, Color.RED);
        ball.setVelocity(new Vector2D(-50, 0));
        world.add(ball);

        world.update(0.1);

        assertEquals(10, ball.getCenter().getX(), EPS);
        assertTrue(ball.getVelocity().getX() > 0);
    }

    @Test
    void update_rightWallCollision_reflectsAndClamps() {
        BoundedWorld world = new BoundedWorld(800, 600);
        BoundedBall ball = new BoundedBall(new Point(790, 100), 10, Color.RED);
        ball.setVelocity(new Vector2D(50, 0));
        world.add(ball);

        world.update(0.1);

        assertEquals(790, ball.getCenter().getX(), EPS);
        assertTrue(ball.getVelocity().getX() < 0);
    }

    @Test
    void update_topWallCollision_reflectsAndClamps() {
        BoundedWorld world = new BoundedWorld(800, 600);
        BoundedBall ball = new BoundedBall(new Point(100, 10), 10, Color.RED);
        ball.setVelocity(new Vector2D(0, -50));
        world.add(ball);

        world.update(0.1);

        assertEquals(10, ball.getCenter().getY(), EPS);
        assertTrue(ball.getVelocity().getY() > 0);
    }

    @Test
    void update_bottomWallCollision_reflectsAndClamps() {
        BoundedWorld world = new BoundedWorld(800, 600);
        BoundedBall ball = new BoundedBall(new Point(100, 590), 10, Color.RED);
        ball.setVelocity(new Vector2D(0, 50));
        world.add(ball);

        world.update(0.1);

        assertEquals(590, ball.getCenter().getY(), EPS);
        assertTrue(ball.getVelocity().getY() < 0);
    }

    @Test
    void update_cornerCollision_reflectsBothAxes() {
        BoundedWorld world = new BoundedWorld(800, 600);
        BoundedBall ball = new BoundedBall(new Point(10, 10), 10, Color.RED);
        ball.setVelocity(new Vector2D(-40, -40));
        world.add(ball);

        world.update(0.1);

        assertEquals(10, ball.getCenter().getX(), EPS);
        assertEquals(10, ball.getCenter().getY(), EPS);
        assertTrue(ball.getVelocity().getX() > 0);
        assertTrue(ball.getVelocity().getY() > 0);
    }

    @Test
    void update_ballCollision_conservesMomentumAndSeparates() {
        BoundedWorld world = new BoundedWorld(800, 600);
        MovableBall ballA = new MovableBall(new Point(200, 300), 10, Color.RED);
        MovableBall ballB = new MovableBall(new Point(220, 300), 10, Color.BLUE);
        ballA.setVelocity(new Vector2D(10, 0));
        ballB.setVelocity(new Vector2D(-5, 0));
        world.add(ballA);
        world.add(ballB);

        Vector2D momentumBefore = totalMomentum(ballA, ballB);
        world.update(0.1);
        Vector2D momentumAfter = totalMomentum(ballA, ballB);

        assertEquals(momentumBefore.getX(), momentumAfter.getX(), EPS);
        double distance = ballA.getCenter().distanceTo(ballB.getCenter());
        assertTrue(distance >= ballA.getRadius() + ballB.getRadius() - EPS);
    }

    @Test
    void update_multipleBallCollisions_allSeparated() {
        BoundedWorld world = new BoundedWorld(800, 600);
        MovableBall ballA = new MovableBall(new Point(300, 300), 10, Color.RED);
        MovableBall ballB = new MovableBall(new Point(318, 300), 10, Color.BLUE);
        MovableBall ballC = new MovableBall(new Point(336, 300), 10, Color.GREEN);
        world.add(ballA);
        world.add(ballB);
        world.add(ballC);

        world.update(0.0);

        List<Ball> balls = world.getBalls();
        for (int i = 0; i < balls.size(); i++) {
            for (int j = i + 1; j < balls.size(); j++) {
                double distance = balls.get(i).getCenter().distanceTo(balls.get(j).getCenter());
                double minDistance = balls.get(i).getRadius() + balls.get(j).getRadius();
                assertTrue(distance >= minDistance - EPS);
            }
        }
    }

    @Test
    void update_integration_movesThenResolvesCollisions() {
        BoundedWorld world = new BoundedWorld(200, 200);
        BoundedBall wallBall = new BoundedBall(new Point(10, 100), 10, Color.RED);
        MovableBall otherBall = new MovableBall(new Point(30, 100), 10, Color.BLUE);
        wallBall.setVelocity(new Vector2D(-20, 0));
        otherBall.setVelocity(new Vector2D(-10, 0));
        world.add(wallBall);
        world.add(otherBall);

        world.update(0.5);

        assertTrue(wallBall.getCenter().getX() >= 10);
        assertTrue(otherBall.getCenter().getX() <= 30);
    }

    @Test
    void inheritance_extendsMovableWorldAndWorld() {
        BoundedWorld world = new BoundedWorld(100, 100);

        assertTrue(world instanceof MovableWorld);
        assertTrue(world instanceof World);
    }

    private Vector2D totalMomentum(MovableBall ballA, MovableBall ballB) {
        double m1 = ballA.getRadius();
        double m2 = ballB.getRadius();
        Vector2D v1 = ballA.getVelocity();
        Vector2D v2 = ballB.getVelocity();
        return new Vector2D((m1 * v1.getX()) + (m2 * v2.getX()),
                (m1 * v1.getY()) + (m2 * v2.getY()));
    }
}
