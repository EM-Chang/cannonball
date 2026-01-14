package com.nhnacademy.common.geometry;

// To centralize the creation logic (options)
public final class BoundsFactory {
    private BoundsFactory() {
    }

    public static Bounds createCircleBounds(Point center, double radius) {
        return new CircleBounds(center, radius);
    }

    public static Bounds createRectangleBounds(double x, double y, double width, double height) {
        return new RectangleBounds(x, y, width, height);
    }
}
