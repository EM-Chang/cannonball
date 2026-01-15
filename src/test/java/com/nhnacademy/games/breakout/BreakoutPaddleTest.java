package com.nhnacademy.games.breakout;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.Ball;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BreakoutPaddleTest {

    @Test
    void testPaddleCreation() {
        BreakoutPaddle paddle = new BreakoutPaddle(
                new Point(350, 550), 100, 20, Color.BLUE, 0.1
        );

        assertEquals(350, paddle.getPosition().getX(), 0.0001);
        assertEquals(550, paddle.getPosition().getY(), 0.0001);
        assertEquals(100, paddle.getWidth(), 0.0001);
        assertEquals(20, paddle.getHeight(), 0.0001);
        assertEquals(Color.BLUE, paddle.getColor());
    }

    @Test
    void testSetTargetX() {
        BreakoutPaddle paddle = new BreakoutPaddle(
                new Point(100, 100), 80, 20, Color.RED, 0.2
        );

        double beforeX = paddle.getPosition().getX();
        paddle.setTargetX(400);
        paddle.move(1.0);

        assertTrue(paddle.getPosition().getX() > beforeX);
    }

    @Test
    void testSmoothMovement() {
        BreakoutPaddle paddle = new BreakoutPaddle(
                new Point(100, 100), 80, 20, Color.RED, 0.1
        );
        double beforeCenterX = paddle.getPosition().getX() + (paddle.getWidth() / 2.0);

        paddle.setTargetX(300);
        paddle.move(1.0);

        double afterCenterX = paddle.getPosition().getX() + (paddle.getWidth() / 2.0);
        assertTrue(afterCenterX > beforeCenterX);
        assertTrue(afterCenterX < 300);
    }

    @Test
    void testClampPosition() {
        BreakoutPaddle paddle = new BreakoutPaddle(
                new Point(450, 100), 80, 20, Color.GREEN, 0.5
        );
        paddle.setBounds(0, 500);

        paddle.setTargetX(1000);
        paddle.move(1.0);

        double maxX = 500 - paddle.getWidth();
        assertTrue(paddle.getPosition().getX() <= maxX);
    }

    @Test
    void testReflectionAngle() {
        BreakoutPaddle paddle = new BreakoutPaddle(
                new Point(350, 550), 100, 20, Color.BLUE, 0.1
        );

        Ball centerBall = new Ball(new Point(400, 540), 10);
        assertEquals(0, paddle.calculateReflectionAngle(centerBall), 0.1);

        Ball leftBall = new Ball(new Point(350, 540), 10);
        assertTrue(paddle.calculateReflectionAngle(leftBall) < 0);

        Ball rightBall = new Ball(new Point(450, 540), 10);
        assertTrue(paddle.calculateReflectionAngle(rightBall) > 0);
    }
}
