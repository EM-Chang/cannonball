package com.nhnacademy.cannongame.SimpleWorldMVP;

import com.nhnacademy.common.world.SimpleWorld;
import javafx.animation.AnimationTimer;
import javafx.scene.canvas.GraphicsContext;

public class GameLoop extends AnimationTimer {
    private final SimpleWorld world;
    private final GraphicsContext graphicsContext;
    private long lastUpdate = 0;

    public GameLoop(SimpleWorld world, GraphicsContext graphicsContext) {
        this.world = world;
        this.graphicsContext = graphicsContext;
    }

    @Override
    public void handle(long now) {
        if (lastUpdate == 0) {
            lastUpdate = now;
            return;
        }
        double deltaTime = (now - lastUpdate) / 1_000_000_000.0;
        lastUpdate = now;

        world.update(deltaTime);
        world.render(graphicsContext);
    }
}
