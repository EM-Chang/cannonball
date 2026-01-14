package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Point;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PointTest {
    @Test
    void constructor_setsCoordinates() {
        Point point = assertDoesNotThrow(() -> new Point(3.5, -7.2));

        assertEquals(3.5, point.getX());
        assertEquals(-7.2, point.getY());
    }

    @Test
    void getters_returnValues() {
        Point point = new Point(1.25, 4.5);

        assertEquals(1.25, point.getX());
        assertEquals(4.5, point.getY());
    }

    @Test
    void distanceTo_returnsExpectedValue() {
        Point origin = new Point(0.0, 0.0);
        Point point = new Point(3.0, 4.0);

        assertEquals(5.0, origin.distanceTo(point));
    }

    @Test
    void fieldsAreFinalAndNoSettersExist_verifiesImmutability() throws NoSuchFieldException {
        assertTrue(Modifier.isFinal(Point.class.getDeclaredField("x").getModifiers()));
        assertTrue(Modifier.isFinal(Point.class.getDeclaredField("y").getModifiers()));

        Method[] methods = Point.class.getDeclaredMethods();
        for (Method method : methods) {
            String name = method.getName();
            boolean looksLikeSetter = name.startsWith("set") && method.getParameterCount() == 1;
            assertFalse(looksLikeSetter, "Point should not have setters");
        }
    }
}
