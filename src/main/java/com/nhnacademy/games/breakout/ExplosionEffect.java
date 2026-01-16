package com.nhnacademy.games.breakout;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import javafx.scene.paint.Color;

public class ExplosionEffect {
    private static final double DEFAULT_DURATION = 0.5;

    private double x;
    private double y;
    private double radius;
    private double timeRemaining = DEFAULT_DURATION;

    public ExplosionEffect(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public void update(double deltaTime) {
        timeRemaining -= deltaTime;
    }

    public boolean isFinished() {
        return timeRemaining <= 0;
    }

    public void paint(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        double alpha = Math.max(0, timeRemaining / DEFAULT_DURATION);
        gc.setFill(Color.rgb(255, 200, 0, alpha));
        gc.fillOval(x - radius, y - radius, radius * 2, radius * 2);
    }
}
