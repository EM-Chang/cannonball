package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.BoundedBall;
import com.nhnacademy.common.world.entityForWorld.MovableBall;
import com.nhnacademy.common.world.entityForWorld.PaintableBall;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BoundedBallTest {

    private BoundedBall ball;

    @BeforeEach
    public void setUp() {
        ball = new BoundedBall(new Point(100, 100), 20, Color.RED);
        ball.setBounds(0, 0, 800, 600);
    }

    @Test
    public void creation_parentPropertiesInitialized() {
        Point center = ball.getCenter();
        assertEquals(100, center.getX(), 0.001, "X 좌표가 올바르게 설정되지 않았습니다");
        assertEquals(100, center.getY(), 0.001, "Y 좌표가 올바르게 설정되지 않았습니다");
        assertEquals(20, ball.getRadius(), 0.001, "반지름이 올바르게 설정되지 않았습니다");
        assertEquals(Color.RED, ball.getColor(), "색상이 올바르게 설정되지 않았습니다");
    }

    @Test
    public void initialBounds_unboundedAllowsFreeMovement() {
        BoundedBall unboundedBall = new BoundedBall(new Point(50, 50), 10, Color.BLUE);

        unboundedBall.setVelocity(new Vector2D(100, 100));
        unboundedBall.move(1.0);

        Point newCenter = unboundedBall.getCenter();
        assertEquals(150, newCenter.getX(), 0.001, "경계가 없을 때 X 이동이 제한되면 안됩니다");
        assertEquals(150, newCenter.getY(), 0.001, "경계가 없을 때 Y 이동이 제한되면 안됩니다");
    }

    /*
    @Test
    public void restitutionSetterGetter_updatesValue() {
        ball.setRestitution(0.9);
        assertEquals(0.9, ball.getRestitution(), 0.001, "반발 계수 설정이 올바르지 않습니다");

        assertThrows(IllegalArgumentException.class, () -> {
            ball.setRestitution(-0.1);
        }, "음수 반발 계수에 대해 예외가 발생하지 않았습니다");

        assertThrows(IllegalArgumentException.class, () -> {
            ball.setRestitution(1.1);
        }, "1보다 큰 반발 계수에 대해 예외가 발생하지 않았습니다");
    }
    */

    @Test
    public void wallCollisionLeft_reflectsVelocity() {
        ball.moveTo(new Point(10, ball.getCenter().getY()));
        ball.setVelocity(new Vector2D(-50, 0));

        ball.move(0.1);

        assertTrue(ball.getVelocity().getX() > 0, "왼쪽 벽 충돌 후 X 속도가 양수가 되어야 합니다");
    }

    @Test
    public void wallCollisionRight_reflectsVelocity() {
        ball.moveTo(new Point(780, ball.getCenter().getY()));
        ball.setVelocity(new Vector2D(50, 0));

        ball.move(0.1);

        assertTrue(ball.getVelocity().getX() < 0, "오른쪽 벽 충돌 후 X 속도가 음수가 되어야 합니다");
    }

    @Test
    public void wallCollisionTop_reflectsVelocity() {
        ball.moveTo(new Point(ball.getCenter().getX(), 10));
        ball.setVelocity(new Vector2D(0, -50));

        ball.move(0.1);

        assertTrue(ball.getVelocity().getY() > 0, "위쪽 벽 충돌 후 Y 속도가 양수가 되어야 합니다");
    }

    @Test
    public void wallCollisionBottom_reflectsVelocity() {
        ball.moveTo(new Point(ball.getCenter().getX(), 580));
        ball.setVelocity(new Vector2D(0, 50));

        ball.move(0.1);

        assertTrue(ball.getVelocity().getY() < 0, "아래쪽 벽 충돌 후 Y 속도가 음수가 되어야 합니다");
    }

    @Test
    public void inheritance_parentTypesAndBehaviorAvailable() {
        assertTrue(ball instanceof MovableBall, "BoundedBall은 MovableBall을 상속받아야 합니다");
        assertTrue(ball instanceof PaintableBall, "BoundedBall은 PaintableBall을 상속받아야 합니다");
        assertTrue(ball instanceof Ball, "BoundedBall은 Ball을 상속받아야 합니다");

        ball.setVelocity(new Vector2D(100, 75));
        Vector2D velocity = ball.getVelocity();
        assertEquals(100, velocity.getX(), 0.001, "상속받은 속도 설정이 작동하지 않습니다");
        assertEquals(75, velocity.getY(), 0.001, "상속받은 속도 설정이 작동하지 않습니다");

        Point oldCenter = ball.getCenter();
        ball.move(0.1);
        Point newCenter = ball.getCenter();
        assertEquals(oldCenter.getX() + 10, newCenter.getX(), 0.001, "상속받은 move 메서드가 작동하지 않습니다");
        assertEquals(oldCenter.getY() + 7.5, newCenter.getY(), 0.001, "상속받은 move 메서드가 작동하지 않습니다");
    }
}
