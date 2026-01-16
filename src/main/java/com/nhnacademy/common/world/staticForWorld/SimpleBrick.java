package com.nhnacademy.common.world.staticForWorld;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Breakable;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import javafx.scene.paint.Color;

public class SimpleBrick extends StaticObject implements Breakable {
    private boolean destroyed = false;
    private int points;

    public SimpleBrick(double x, double y, double width, double height, Color color, int points) {
        super(x, y, width, height, color);
        this.points = points;
    }

    @Override
    public void hit(int damage) {
        destroyed = true;
    }

    @Override
    public boolean isBroken() {
        return destroyed;
    }

    @Override
    public int getPoints() {
        return points;
    }

    @Override
    public void paint(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        if (!destroyed) {
            gc.setFill(color.darker());
            gc.fillRect(x + 2, y + 2, width, height);
            gc.setFill(color);
            gc.fillRect(x, y, width, height);
        }
    }
}
