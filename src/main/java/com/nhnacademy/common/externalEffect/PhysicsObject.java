package com.nhnacademy.common.externalEffect;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;

public interface PhysicsObject {
    Point getPosition();

    Vector2D getVelocity();

    void setVelocity(Vector2D velocity);

    double getMass();

    void applyForce(Vector2D force);

    void update(double deltaTime);
}
