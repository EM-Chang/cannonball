package com.nhnacademy.common.studyLab.factory;

import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.CircleBounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.RectangleBounds;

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
