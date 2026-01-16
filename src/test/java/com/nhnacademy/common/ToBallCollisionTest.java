package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.internalPhysics.ToBallCollision;
import com.nhnacademy.common.world.Balls.Ball;
import com.nhnacademy.common.world.Balls.MovableBall;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ToBallCollisionTest {

    @Test
    public void areColliding_overlapThenSeparated_returnsTrueThenFalse() {
        Ball ball1 = new Ball(new Point(100, 100), 30);
        Ball ball2 = new Ball(new Point(150, 100), 30);

        assertTrue(ToBallCollision.areColliding(ball1, ball2));

        ball2.moveTo(new Point(200, 100));
        assertFalse(ToBallCollision.areColliding(ball1, ball2));
    }

    @Test
    public void resolveElasticCollision_conservesMomentum() {
        MovableBall ball1 = new MovableBall(new Point(100, 100), 20);
        ball1.setVelocity(new Vector2D(100, 0));

        MovableBall ball2 = new MovableBall(new Point(140, 100), 20);
        ball2.setVelocity(new Vector2D(-100, 0));

        double totalMomentumBefore =
                ball1.getRadius() * ball1.getVelocity().getX()
                        + ball2.getRadius() * ball2.getVelocity().getX();

        ToBallCollision.resolveElasticCollision(ball1, ball2);

        double totalMomentumAfter =
                ball1.getRadius() * ball1.getVelocity().getX()
                        + ball2.getRadius() * ball2.getVelocity().getX();

        assertEquals(totalMomentumBefore, totalMomentumAfter, 0.001);
    }

    @Test
    public void separateBalls_overlappingSeparatesToNonOverlap() {
        MovableBall ball1 = new MovableBall(new Point(100, 100), 20);
        MovableBall ball2 = new MovableBall(new Point(125, 100), 20);

        assertTrue(ToBallCollision.areColliding(ball1, ball2), "공들이 겹쳐있어야 합니다");

        ToBallCollision.separateBalls(ball1, ball2);

        assertFalse(ToBallCollision.areColliding(ball1, ball2),
                "분리 후에도 공들이 겹쳐있습니다");

        Point center1 = ball1.getCenter();
        Point center2 = ball2.getCenter();
        double distance = Math.sqrt(Math.pow(center2.getX() - center1.getX(), 2)
                + Math.pow(center2.getY() - center1.getY(), 2));
        assertTrue(distance >= 40, "분리 후 거리가 반지름 합보다 작습니다");
    }
}
