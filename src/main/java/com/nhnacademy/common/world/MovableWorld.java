package com.nhnacademy.common.world;

import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.MovableBall;

public class MovableWorld extends World {
    public MovableWorld(int width, int height) {
        super(width, height);
    }

    public void update(double deltaTime) {
        for (Ball ball : getBalls()) {
            if (ball instanceof MovableBall) {
                ((MovableBall) ball).move(deltaTime);
            }
        }
    }
}
