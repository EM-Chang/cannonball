package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.CircleBounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.RectangleBounds;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.SimpleMovableBall;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AbstractTypeTest {

    @Test
    public void testVector2DOperations() {
        Vector2D v1 = new Vector2D(3, 4);
        assertEquals(5.0, v1.magnitude(), 0.001);

        Vector2D v2 = v1.normalize();
        assertEquals(1.0, v2.magnitude(), 0.001);
        assertEquals(0.6, v2.getX(), 0.001);
        assertEquals(0.8, v2.getY(), 0.001);
    }

    @Test
    public void testBoundsContainment() {
        Bounds outer = new RectangleBounds(0, 0, 200, 200);
        Bounds inner = new CircleBounds(100, 100, 50);

        assertTrue(outer.contains(inner));
        assertFalse(inner.contains(outer));

        assertTrue(outer.contains(100, 100));
        assertTrue(inner.contains(100, 100));
    }

    @Test
    public void testAbstractBallUpdate() {
        SimpleMovableBall ball = new SimpleMovableBall(new Point(100, 100), 20);
        ball.setVelocity(new Vector2D(50, 30));

        Point oldCenter = ball.getCenter();
        double oldX = oldCenter.getX();
        double oldY = oldCenter.getY();

        ball.update(1.0);

        Point newCenter = ball.getCenter();
        assertEquals(oldX + 50, newCenter.getX(), 0.001);
        assertEquals(oldY + 30, newCenter.getY(), 0.001);

        // Bounds도 업데이트되었는지 확인
        assertEquals(newCenter.getX(), ball.getBounds().getCenterX(), 0.001);
        assertEquals(newCenter.getY(), ball.getBounds().getCenterY(), 0.001);
    }
}
