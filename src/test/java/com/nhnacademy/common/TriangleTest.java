package com.nhnacademy.common;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Paintable;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.studyLab.Triangle;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TriangleTest {

    @Test
    void implementsAllInterfaces() {
        Triangle triangle = new Triangle(
                new Point(0, 0),
                new Point(1, 0),
                new Point(0, 1)
        );

        assertTrue(triangle instanceof Paintable);
        assertTrue(triangle instanceof Movable);
        assertTrue(triangle instanceof Collidable);
    }

    @Test
    void getCenter_returnsCentroid() {
        Triangle triangle = new Triangle(
                new Point(0, 0),
                new Point(3, 0),
                new Point(0, 3)
        );

        Point center = triangle.getCenter();

        assertEquals(1.0, center.getX(), 0.0001);
        assertEquals(1.0, center.getY(), 0.0001);
    }

    @Test
    void getBounds_returnsBoundingRectangle() {
        Triangle triangle = new Triangle(
                new Point(-1, 2),
                new Point(3, 5),
                new Point(0, -2)
        );

        Bounds bounds = triangle.getBounds();

        assertEquals(-1.0, bounds.getMinX(), 0.0001);
        assertEquals(-2.0, bounds.getMinY(), 0.0001);
        assertEquals(3.0, bounds.getMaxX(), 0.0001);
        assertEquals(5.0, bounds.getMaxY(), 0.0001);
    }

    @Test
    void move_translatesAllPoints() {
        Triangle triangle = new Triangle(
                new Point(0, 0),
                new Point(2, 0),
                new Point(0, 2)
        );
        triangle.setVelocity(new Vector2D(2, -1));

        triangle.move(0.5);

        Point p1 = readPoint(triangle, "p1");
        Point p2 = readPoint(triangle, "p2");
        Point p3 = readPoint(triangle, "p3");

        assertEquals(1.0, p1.getX(), 0.0001);
        assertEquals(-0.5, p1.getY(), 0.0001);
        assertEquals(3.0, p2.getX(), 0.0001);
        assertEquals(-0.5, p2.getY(), 0.0001);
        assertEquals(1.0, p3.getX(), 0.0001);
        assertEquals(1.5, p3.getY(), 0.0001);
    }

    private Point readPoint(Triangle triangle, String fieldName) {
        try {
            Field field = Triangle.class.getDeclaredField(fieldName);
            field.setAccessible(true);
            return (Point) field.get(triangle);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new IllegalStateException("failed to access " + fieldName, e);
        }
    }
}
