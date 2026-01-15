package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.physics.CollisionDetector;
import com.nhnacademy.common.world.entityForWorld.BoundedBall;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class WallCollisionTest {

    @Test
    public void checkWallCollision_noCollisionThenLeftCollision() {
        BoundedBall ball = new BoundedBall(new Point(50, 300), 20);

        CollisionDetector.WallCollision collision = CollisionDetector.checkWallCollision(
                ball, 0, 0, 800, 600
        );

        assertNull(collision, "충돌이 없을 때는 null이 반환되어야 합니다");

        ball.moveTo(new Point(15, 300));
        collision = CollisionDetector.checkWallCollision(
                ball, 0, 0, 800, 600
        );

        assertEquals(CollisionDetector.Wall.LEFT, collision.getWall());
        assertEquals(5, collision.getPenetration(), 0.001);
    }
}
