package com.nhnacademy.common.world.Balls;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.BreakoutGameContext;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.PowerUpProvider.PowerUpType;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class PowerUp extends Ball {
    private static final double FALL_SPEED = 100;
    private static final double RADIUS = 15;

    private final PowerUpType type;
    private boolean collected = false;

    public PowerUp(double x, double y, PowerUpType type) {
        super(x, y, RADIUS);
        if (type == null) {
            throw new IllegalArgumentException("type must not be null");
        }
        this.type = type;
        setColor(type.getColor());
        setVelocity(new Vector2D(0, FALL_SPEED));
    }

    public PowerUpType getType() {
        return type;
    }

    public boolean isCollected() {
        return collected;
    }

    public void collect() {
        collected = true;
    }

    @Override
    public void paint(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        if (collected) {
            return;
        }
        Point center = getCenter();
        double radius = getRadius();
        gc.setFill(type.getColor());
        gc.fillOval(center.getX() - radius, center.getY() - radius, radius * 2, radius * 2);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(type.getSymbol(), center.getX(), center.getY() + 5);
    }

    @Override
    public void move(double deltaTime) {
        Point center = getCenter();
        double newY = center.getY() + (FALL_SPEED * deltaTime);
        moveTo(new Point(center.getX(), newY));
    }

    public void applyEffect(BreakoutGameContext game) {
        if (game == null) {
            throw new IllegalArgumentException("game must not be null");
        }
        collected = true;
        if (type == PowerUpType.WIDER_PADDLE) {
            game.expandPaddle(1.5, type.getDuration());
        } else if (type == PowerUpType.MULTI_BALL) {
            game.createMultiBalls();
        } else if (type == PowerUpType.EXTRA_LIFE) {
            game.addLife();
        } else if (type == PowerUpType.LASER) {
            game.enableLaser(type.getDuration());
        } else if (type == PowerUpType.SLOW_BALL) {
            game.slowBall(type.getDuration());
        } else if (type == PowerUpType.STICKY_PADDLE) {
            game.enableStickyPaddle(type.getDuration());
        }
    }
}
