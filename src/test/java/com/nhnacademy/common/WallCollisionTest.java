package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.internalPhysics.ToWallCollision;
import com.nhnacademy.common.world.Balls.BoundedBall;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class WallCollisionTest {

    @Test
    public void checkWallCollision_noCollisionThenLeftCollision() {
        BoundedBall ball = new BoundedBall(new Point(50, 300), 20);

        ToWallCollision.WallCollision collision = ToWallCollision.checkWallCollision(
                ball, 0, 0, 800, 600
        );

        assertNull(collision, "충돌이 없을 때는 null이 반환되어야 합니다");

        ball.moveTo(new Point(15, 300));
        collision = ToWallCollision.checkWallCollision(
                ball, 0, 0, 800, 600
        );

        assertEquals(ToWallCollision.Wall.LEFT, collision.wall());
        assertEquals(5, collision.penetration(), 0.001);
    }
}
