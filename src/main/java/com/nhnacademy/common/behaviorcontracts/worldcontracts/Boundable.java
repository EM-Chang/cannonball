package com.nhnacademy.common.behaviorcontracts.worldcontracts;

import com.nhnacademy.common.geometry.Bounds;

public interface Boundable {
    Bounds getBounds();

    default boolean isColliding(Boundable other) {
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
        return getBounds().intersects(other.getBounds());
    }
}
