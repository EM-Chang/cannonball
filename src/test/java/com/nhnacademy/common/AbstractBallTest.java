package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.CircleBounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.AbstractBall;
import com.nhnacademy.common.world.entityForWorld.SimpleMovableBall;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AbstractBallTest {
    private static final double TOLERANCE = 1e-9;

    private TestBall ball;

    @BeforeEach
    public void setUp() {
        ball = new TestBall(new Point(100, 100), 20);
    }

    @Test
    public void testAbstractBallCreation() {
        assertTrue(Modifier.isAbstract(AbstractBall.class.getModifiers()));
        Point center = ball.getCenter();
        assertEquals(100, center.getX(), 0.001, "AbstractBall X 좌표가 잘못되었습니다");
        assertEquals(100, center.getY(), 0.001, "AbstractBall Y 좌표가 잘못되었습니다");
        assertEquals(20, ball.getRadius(), 0.001, "AbstractBall 반지름이 잘못되었습니다");

        SimpleMovableBall movableBall = new SimpleMovableBall(new Point(50, 50), 10);
        Vector2D velocity = movableBall.getVelocity();
        assertEquals(0.0, velocity.getX(), 0.001, "초기 X 속도가 0이 아닙니다");
        assertEquals(0.0, velocity.getY(), 0.001, "초기 Y 속도가 0이 아닙니다");
    }

    @Test
    public void testTemplateMethodPattern() {
        ball.setVelocity(new Vector2D(50, 30));

        ball.update(0.1);

        assertTrue(ball.isUpdateCalled(), "performUpdate 메서드가 호출되지 않았습니다");
        assertEquals(0.1, ball.getLastDeltaTime(), 0.001, "deltaTime이 올바르게 전달되지 않았습니다");
        assertEquals(105, ball.getX(), 0.001, "Template Method를 통한 X 이동이 잘못되었습니다");
        assertEquals(103, ball.getY(), 0.001, "Template Method를 통한 Y 이동이 잘못되었습니다");
    }

    @Test
    public void testVelocityMethods() {
        ball.setVelocity(new Vector2D(75, 50));

        assertEquals(75, ball.getDx(), 0.001, "벡터 속도 설정 X가 잘못되었습니다");
        assertEquals(50, ball.getDy(), 0.001, "벡터 속도 설정 Y가 잘못되었습니다");

        Vector2D velocity = ball.getVelocity();
        assertEquals(75, velocity.getX(), 0.001, "벡터 속도 조회 X가 잘못되었습니다");
        assertEquals(50, velocity.getY(), 0.001, "벡터 속도 조회 Y가 잘못되었습니다");
    }

    @Test
    public void testBoundsIntegration() {
        Bounds bounds = ball.getBounds();

        assertNotNull(bounds);
        assertTrue(bounds instanceof CircleBounds, "AbstractBall의 bounds는 CircleBounds여야 합니다");

        CircleBounds circleBounds = (CircleBounds) bounds;
        assertEquals(100, circleBounds.getCenterX(), 0.001, "Bounds 중심 X가 잘못되었습니다");
        assertEquals(100, circleBounds.getCenterY(), 0.001, "Bounds 중심 Y가 잘못되었습니다");
        assertEquals(20, circleBounds.getRadius(), 0.001, "Bounds 반지름이 잘못되었습니다");
    }

    @Test
    public void testMultipleUpdates() {
        ball.setVelocity(new Vector2D(10, 5));

        for (int i = 0; i < 5; i++) {
            ball.resetUpdateFlag();
            ball.update(0.1);
            assertTrue(ball.isUpdateCalled(), "매번 performUpdate가 호출되어야 합니다");
        }

        assertEquals(105, ball.getX(), 0.001, "5번 업데이트 후 X 위치가 잘못되었습니다");
        assertEquals(102.5, ball.getY(), 0.001, "5번 업데이트 후 Y 위치가 잘못되었습니다");
    }

    @Test
    public void testHookMethods() {
        ball.update(0.1);

        assertTrue(ball.isUpdateCalled(), "핵심 업데이트 로직이 호출되었습니다");
        assertFalse(ball.isBeforeCalledMissing);
        assertFalse(ball.isAfterCalledMissing);
    }

    // AbstractBall을 상속받는 테스트용 구현체
    static class TestBall extends AbstractBall {
        private boolean updateCalled = false;
        private double lastDeltaTime;
        private Vector2D velocity = new Vector2D(0, 0);
        private boolean isBeforeCalledMissing = true;
        private boolean isAfterCalledMissing = true;

        TestBall(Point center, double radius) {
            super(center, radius);
        }

        @Override
        protected void beforeUpdate() {
            isBeforeCalledMissing = false;
        }

        @Override
        protected void performUpdate(double deltaTime) {
            this.updateCalled = true;
            this.lastDeltaTime = deltaTime;
            setX(getX() + getDx() * deltaTime);
            setY(getY() + getDy() * deltaTime);
        }

        @Override
        protected void afterUpdate() {
            isAfterCalledMissing = false;
        }

        public void setVelocity(Vector2D velocity) {
            this.velocity = velocity;
        }

        public Vector2D getVelocity() {
            return velocity;
        }

        double getDx() {
            return velocity.getX();
        }

        double getDy() {
            return velocity.getY();
        }

        public double getX() {
            return getCenter().getX();
        }

        public double getY() {
            return getCenter().getY();
        }

        void setX(double x) {
            moveTo(new Point(x, getCenter().getY()));
        }

        void setY(double y) {
            moveTo(new Point(getCenter().getX(), y));
        }

        boolean isUpdateCalled() {
            return updateCalled;
        }

        double getLastDeltaTime() {
            return lastDeltaTime;
        }

        void resetUpdateFlag() {
            updateCalled = false;
        }
    }
}
