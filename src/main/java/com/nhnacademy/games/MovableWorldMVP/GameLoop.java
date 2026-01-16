package com.nhnacademy.games.MovableWorldMVP;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.world.MovableWorld;
import javafx.animation.AnimationTimer;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;

public class GameLoop extends AnimationTimer {
    private final MovableWorld world;
    private final PhysicsEngine physicsEngine;
    private final TrailVisualizer trailVisualizer;
    private final RenderContext drawingContext;
    private final GraphicsContext graphicsContext;
    private final Label fpsLabel;
    private final Label countLabel;
    private boolean paused;

    private long lastUpdate = 0;
    private int frameCount = 0;
    private long lastFpsTime = 0;

    public GameLoop(MovableWorld world,
                    PhysicsEngine physicsEngine,
                    TrailVisualizer trailVisualizer,
                    RenderContext drawingContext,
                    GraphicsContext graphicsContext,
                    Label fpsLabel,
                    Label countLabel) {
        this.world = world;
        this.physicsEngine = physicsEngine;
        this.trailVisualizer = trailVisualizer;
        this.drawingContext = drawingContext;
        this.graphicsContext = graphicsContext;
        this.fpsLabel = fpsLabel;
        this.countLabel = countLabel;
    }

    public void setPaused(boolean paused) {
        this.paused = paused;
    }

    @Override
    public void handle(long now) {
        if (isFirstFrame(now)) {
            return;
        }
        double deltaTime = computeDeltaTimeSeconds(now);
        updateSimulation(deltaTime);
        renderFrame();
        updateFps(now);
    }

    private boolean isFirstFrame(long now) {
        if (lastUpdate != 0) {
            return false;
        }
        lastUpdate = now;
        lastFpsTime = now;
        return true;
    }

    private double computeDeltaTimeSeconds(long now) {
        double deltaTime = (now - lastUpdate) / 1_000_000_000.0;
        lastUpdate = now;
        return deltaTime;
    }

    private void updateSimulation(double deltaTime) {
        if (!paused) {
            physicsEngine.update(world, deltaTime, trailVisualizer);
        }
        trailVisualizer.prune(world);
    }

    private void renderFrame() {
        world.draw(drawingContext);
        trailVisualizer.draw(graphicsContext);
        updateBallCountLabel();
    }

    private void updateFps(long now) {
        frameCount++;
        if (now - lastFpsTime >= 1_000_000_000L) {
            fpsLabel.setText("FPS: " + frameCount);
            frameCount = 0;
            lastFpsTime = now;
        }
    }

    private void updateBallCountLabel() {
        countLabel.setText("Balls: " + world.getBallCount());
    }
}
