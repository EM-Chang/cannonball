package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.MovableBall;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MovableBallTest {
    private MovableBall ball;

    @BeforeEach
    public void setUp() {
        ball = new MovableBall(new Point(100, 100), 20, Color.RED);
        ball.setVelocity(new Vector2D(60, 80)); // 60, 80 pixels/second
    }

    @Test
    public void constructor_defaultVelocity_isZero() {
        MovableBall newBall = new MovableBall(new Point(0, 0), 10, Color.RED);
        assertEquals(0, newBall.getVelocity().getX());
        assertEquals(0, newBall.getVelocity().getY());
    }

    @Test
    public void move_deltaTime_updatesCenter() {
        Point originalCenter = ball.getCenter();

        ball.move(0.5); // 0.5초 이동

        Point newCenter = ball.getCenter();
        assertEquals(originalCenter.getX() + 30, newCenter.getX(), 0.001);
        assertEquals(originalCenter.getY() + 40, newCenter.getY(), 0.001);
    }

    @Test
    public void velocityMagnitude_returnsExpectedLength() {
        assertEquals(100, ball.getVelocity().magnitude(), 0.001); // sqrt(60^2 + 80^2) = 100
    }

    @Test
    public void velocityDirection_matchesExpectedAngles() {
        MovableBall rightBall = new MovableBall(new Point(0, 0), 10, Color.RED);
        rightBall.setVelocity(new Vector2D(10, 0));
        double rightDirection = Math.atan2(0, 10);
        assertEquals(0, rightDirection, 0.001); // 오른쪽 = 0 라디안

        MovableBall upBall = new MovableBall(new Point(0, 0), 10, Color.BLUE);
        upBall.setVelocity(new Vector2D(0, -10));
        double upDirection = Math.atan2(-10, 0);
        assertEquals(-Math.PI / 2, upDirection, 0.001); // 위쪽 = -π/2
    }
}
