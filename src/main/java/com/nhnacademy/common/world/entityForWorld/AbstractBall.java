package com.nhnacademy.common.world.entityForWorld;

import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.CircleBounds;
import com.nhnacademy.common.geometry.Point;

public abstract class AbstractBall extends Ball {
    protected Bounds bounds;

    protected AbstractBall(Point center, double radius) {
        super(center, radius);
        updateBounds();
    }

    public Bounds getBounds() {
        return bounds;
    }

    public final void update(double deltaTime) {
        beforeUpdate(); // get user input or option (gravity, friction)
        performUpdate(deltaTime); // calc physics
        afterUpdate(); // update state and effect(sound)
        updateBounds(); // concrete method : defined in abstraction class
    }

    protected void beforeUpdate() {
        // hook : does nothing by default but can be overridden to add behavior.
    }

    protected abstract void performUpdate(double deltaTime);

    protected void afterUpdate() {
        // hook : does nothing by default but can be overridden to add behavior.
    }

    private void updateBounds() { // “충돌/경계용 영역”을 갱신
        Point center = getCenter();
        bounds = new CircleBounds(center.getX(), center.getY(), getRadius());
    }
}
