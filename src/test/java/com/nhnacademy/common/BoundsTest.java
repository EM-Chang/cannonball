package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.CircleBounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.RectangleBounds;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BoundsTest {
    private static final double TOLERANCE = 1e-6;

    @Test
    void rectangleBounds_creation_storesCoordinatesAndSize() {
        RectangleBounds bounds = new RectangleBounds(10, 20, 30, 40);

        assertEquals(10, bounds.getMinX(), TOLERANCE);
        assertEquals(20, bounds.getMinY(), TOLERANCE);
        assertEquals(40, bounds.getMaxX(), TOLERANCE);
        assertEquals(60, bounds.getMaxY(), TOLERANCE);
        assertEquals(30, bounds.getWidth(), TOLERANCE);
        assertEquals(40, bounds.getHeight(), TOLERANCE);
    }

    @Test
    void circleBounds_creation_storesCenterAndRadius() {
        CircleBounds bounds = new CircleBounds(5, -5, 12);

        assertEquals(5, bounds.getCenterX(), TOLERANCE);
        assertEquals(-5, bounds.getCenterY(), TOLERANCE);
        assertEquals(24, bounds.getWidth(), TOLERANCE);
        assertEquals(24, bounds.getHeight(), TOLERANCE);
    }

    @Test
    void containsPoint_checksMembership() {
        Bounds bounds = new RectangleBounds(0, 0, 10, 10);

        assertTrue(bounds.contains(new Point(5, 5)));
        assertTrue(bounds.contains(new Point(0, 0)));
        assertFalse(bounds.contains(new Point(11, 5)));
        assertFalse(bounds.contains(new Point(5, -1)));
    }

    @Test
    void intersectsBounds_checksOverlap() {
        Bounds base = new RectangleBounds(0, 0, 10, 10);
        Bounds overlapping = new RectangleBounds(5, 5, 10, 10);
        Bounds separate = new RectangleBounds(20, 20, 5, 5);

        assertTrue(base.intersects(overlapping));
        assertFalse(base.intersects(separate));
    }

    @Test
    void validation_rejectsNonPositiveSize() {
        assertThrows(IllegalArgumentException.class, () -> new RectangleBounds(0, 0, 0, 10));
        assertThrows(IllegalArgumentException.class, () -> new RectangleBounds(0, 0, 10, -1));
        assertThrows(IllegalArgumentException.class, () -> new CircleBounds(0, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> new CircleBounds(0, 0, -2));
    }
}
