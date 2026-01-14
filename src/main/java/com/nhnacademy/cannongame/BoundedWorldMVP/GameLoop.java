package com.nhnacademy.cannongame.BoundedWorldMVP;

import com.nhnacademy.common.world.BoundedWorld;
import javafx.animation.AnimationTimer;

public class GameLoop extends AnimationTimer {
    private final BoundedWorld world;
    private final FrameCallbacks callbacks;
    private long lastTime = 0;

    public GameLoop(BoundedWorld world, FrameCallbacks callbacks) {
        if (world == null) {
            throw new IllegalArgumentException("world must not be null");
        }
        if (callbacks == null) {
            throw new IllegalArgumentException("callbacks must not be null");
        }
        this.world = world;
        this.callbacks = callbacks;
    }

    @Override
    public void handle(long now) {
        if (lastTime == 0) {
            lastTime = now;
            return;
        }
        double deltaTime = (now - lastTime) / 1_000_000_000.0;
        // AnimationTimer provides now in nanoseconds
        lastTime = now;
        callbacks.onBeforeUpdate(deltaTime);
        world.update(deltaTime);
        callbacks.onAfterUpdate();
    }

    public interface FrameCallbacks {
        void onBeforeUpdate(double deltaTime);

        void onAfterUpdate();
    }
}
