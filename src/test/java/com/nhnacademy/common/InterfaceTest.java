package com.nhnacademy.common;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Paintable;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.world.Balls.Ball;
import com.nhnacademy.common.world.Balls.Box;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

class InterfaceTest {

    @Test
    void testMultipleInterfaces() {
        Ball ball = new Ball(new Point(100, 100), 20);

        assertTrue(ball instanceof Paintable);
        assertTrue(ball instanceof Movable);
        assertTrue(ball instanceof Collidable);
    }

    @Test
    void testPolymorphism() {
        List<Paintable> paintables = new ArrayList<>();
        paintables.add(new Ball(new Point(0, 0), 10));
        paintables.add(new Box(new Point(0, 0), 20, 20, Color.GRAY, CollisionAction.BOUNCE));

        RenderContext gc = mock(RenderContext.class);
        for (Paintable p : paintables) {
            p.paint(gc);
        }
    }

    @Test
    void testCollisionActions() {
        Ball ball = new Ball(new Point(50, 50), 10);
        ball.setVelocity(new Vector2D(100, 0));
        ball.setCollisionAction(CollisionAction.BOUNCE);

        Box wall = new Box(new Point(55, 0), 10, 100, Color.GRAY, CollisionAction.BOUNCE);

        assertTrue(ball.isColliding(wall));

        double oldDx = ball.getVelocity().getX();
        ball.handleCollision(wall);

        assertEquals(-oldDx, ball.getVelocity().getX(), 0.001);
    }
}
