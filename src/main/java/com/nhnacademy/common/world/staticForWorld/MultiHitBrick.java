package com.nhnacademy.common.world.staticForWorld;

import com.nhnacademy.common.behaviorcontracts.MultiHit;
import com.nhnacademy.common.render.DrawingContext;
import javafx.scene.paint.Color;

public class MultiHitBrick extends SimpleBrick implements MultiHit {
    private int hitPoints;
    private int maxHitPoints;

    public MultiHitBrick(double x, double y, double width, double height,
                         Color color, int points, int maxHitPoints) {
        super(x, y, width, height, color, points);
        if (maxHitPoints <= 0) {
            throw new IllegalArgumentException("maxHitPoints must be > 0");
        }
        this.maxHitPoints = maxHitPoints;
        this.hitPoints = maxHitPoints;
    }

    @Override
    public int getHitPoints() {
        return hitPoints;
    }

    @Override
    public int getMaxHitPoints() {
        return maxHitPoints;
    }

    @Override
    public void hit(int damage) {
        hitPoints -= damage;
        if (hitPoints <= 0) {
            super.hit(damage);
        }
    }

    @Override
    public void paint(DrawingContext gc) {
        super.paint(gc);
        if (!isBroken() && hitPoints < maxHitPoints) {
            gc.setStroke(Color.BLACK);
            gc.strokeLine(x + 5, y + height / 2.0, x + width - 5, y + height / 2.0);
        }
    }
}
