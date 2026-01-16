package com.nhnacademy.common;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Boundable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Paintable;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.CircleBounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.RectangleBounds;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.world.Balls.Ball;
import com.nhnacademy.common.world.Balls.Box;
import com.nhnacademy.common.world.Balls.MovableBox;
import com.nhnacademy.common.studyLab.Triangle;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InterfaceDesignTest {

    @Test
    void testPaintableInterface() {
        Ball ball = new Ball(new Point(100, 100), 20);
        Box box = new Box(new Point(200, 200), 50, 40, Color.GRAY, CollisionAction.BOUNCE);
        Triangle triangle = new Triangle(new Point(300, 300), new Point(330, 300), new Point(300, 330));

        assertTrue(ball instanceof Paintable, "Ball이 Paintable을 구현하지 않았습니다");
        assertTrue(box instanceof Paintable, "Box가 Paintable을 구현하지 않았습니다");
        assertTrue(triangle instanceof Paintable, "Triangle이 Paintable을 구현하지 않았습니다");

        RenderContext gc = Mockito.mock(RenderContext.class);
        assertDoesNotThrow(() -> ball.paint(gc), "Ball.paint() 호출 시 예외 발생");
        assertDoesNotThrow(() -> box.paint(gc), "Box.paint() 호출 시 예외 발생");
        assertDoesNotThrow(() -> triangle.paint(gc), "Triangle.paint() 호출 시 예외 발생");
    }

    @Test
    void testMovableInterface() {
        Ball ball = new Ball(new Point(100, 100), 20);
        MovableBox movableBox = new MovableBox(new Point(200, 200), 50, 40,
                Color.GRAY, CollisionAction.BOUNCE, new Vector2D(0, 0));
        Triangle triangle = new Triangle(new Point(300, 300), new Point(330, 300), new Point(300, 330));

        assertTrue(ball instanceof Movable, "Ball이 Movable을 구현하지 않았습니다");
        assertTrue(movableBox instanceof Movable, "MovableBox가 Movable을 구현하지 않았습니다");
        assertTrue(triangle instanceof Movable, "Triangle이 Movable을 구현하지 않았습니다");

        ball.setVelocity(new Vector2D(50, 30));
        assertEquals(50, ball.getVelocity().getX(), 0.001, "Ball getVelocity().getX() 작동하지 않음");
        assertEquals(30, ball.getVelocity().getY(), 0.001, "Ball getVelocity().getY() 작동하지 않음");

        double oldX = ball.getCenter().getX();
        double oldY = ball.getCenter().getY();
        ball.move(1.0);
        assertNotEquals(oldX, ball.getCenter().getX(), "Ball이 이동하지 않았습니다");
        assertNotEquals(oldY, ball.getCenter().getY(), "Ball이 이동하지 않았습니다");
    }

    @Test
    void testCollidableInterface() {
        Ball ball = new Ball(new Point(100, 100), 20);
        Box box = new Box(new Point(90, 90), 30, 30, Color.GRAY, CollisionAction.BOUNCE);

        assertTrue(ball instanceof Collidable, "Ball이 Collidable을 구현하지 않았습니다");
        assertTrue(box instanceof Collidable, "Box가 Collidable을 구현하지 않았습니다");

        Bounds ballBounds = ball.getBounds();
        Bounds boxBounds = box.getBounds();
        assertNotNull(ballBounds, "Ball getBounds()가 null을 반환했습니다");
        assertNotNull(boxBounds, "Box getBounds()가 null을 반환했습니다");

        assertTrue(((Collidable) ball).isColliding(box), "충돌하는 객체들이 충돌하지 않는다고 판단되었습니다");

        assertDoesNotThrow(() -> ball.handleCollision(box), "handleCollision 호출 시 예외 발생");
    }

    @Test
    void testBoundableInterface() {
        Ball ball = new Ball(new Point(100, 100), 20);
        Box box = new Box(new Point(200, 200), 50, 40, Color.GRAY, CollisionAction.BOUNCE);

        assertTrue(ball instanceof Boundable, "Ball이 Boundable을 구현하지 않았습니다");
        assertTrue(box instanceof Boundable, "Box가 Boundable을 구현하지 않았습니다");

        Bounds ballBounds = ball.getBounds();
        assertTrue(ballBounds instanceof CircleBounds, "Ball은 CircleBounds를 반환해야 합니다");

        Bounds boxBounds = box.getBounds();
        assertTrue(boxBounds instanceof RectangleBounds, "Box는 RectangleBounds를 반환해야 합니다");
    }
}
