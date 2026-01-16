package com.nhnacademy.common.behaviorcontracts.worldcontracts;

import com.nhnacademy.common.geometry.Vector2D;

public interface Movable {
    void move(double deltaTime);

    Vector2D getVelocity();

    void setVelocity(Vector2D velocity);
}
