package com.nhnacademy.common.world.staticForWorld;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Breakable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.CollisionAction;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.world.TargetType;
import java.util.Random;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class Target extends StaticObject implements Breakable, Collidable {
    private static final double CRACK_THRESHOLD = 0.5;

    private final TargetType type;
    private final int points;
    private final double maxHealth;
    private double health;
    private boolean destroyed;
    private CollisionAction collisionAction = CollisionAction.BOUNCE;
    private final Random crackRandom;

    public Target(double x, double y, double width, double height, TargetType type) {
        super(x, y, width, height, type.getColor());
        if (type == null) {
            throw new IllegalArgumentException("type must not be null");
        }
        this.type = type;
        this.points = type.getPoints();
        this.maxHealth = type.getDurability();
        this.health = maxHealth;
        long seed = Double.doubleToLongBits(x * y);
        this.crackRandom = new Random(seed);
    }

    public TargetType getType() {
        return type;
    }

    public double getHealth() {
        return health;
    }

    public double getMaxHealth() {
        return maxHealth;
    }

    @Override
    public void hit(int damage) {
        takeDamage(damage);
    }

    @Override
    public boolean isBroken() {
        return destroyed;
    }

    @Override
    public int getPoints() {
        return points;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    @Override
    public void paint(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        if (destroyed) {
            return;
        }
        double healthRatio = health / maxHealth;
        Color base = type.getColor().deriveColor(0, 1, healthRatio, 1);

        gc.setFill(base);
        gc.fillRect(x, y, width, height);
        gc.setStroke(Color.BLACK);
        gc.strokeRect(x, y, width, height);

        if (healthRatio <= CRACK_THRESHOLD) {
            drawCracks(gc);
        }

        if (type == TargetType.TNT) {
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(12));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("TNT", x + (width / 2.0), y + (height / 2.0) + 4);
        }
    }

    @Override
    public void handleCollision(Collidable other) {
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
        takeDamage(1.0);
        if (destroyed && type == TargetType.TNT) {
            triggerExplosion();
        }
    }

    public void takeDamage(double damage) {
        if (damage <= 0) {
            return;
        }
        health -= damage;
        if (health <= 0) {
            health = 0;
            destroyed = true;
        }
    }

    private void drawCracks(RenderContext gc) {
        gc.setStroke(Color.color(0, 0, 0, 0.6));
        int lines = 3;
        for (int i = 0; i < lines; i++) {
            double startX = x + (crackRandom.nextDouble() * width);
            double startY = y + (crackRandom.nextDouble() * height);
            double endX = x + (crackRandom.nextDouble() * width);
            double endY = y + (crackRandom.nextDouble() * height);
            gc.strokeLine(startX, startY, endX, endY);
        }
    }

    private void triggerExplosion() {
        // TODO: apply area damage and spawn explosion effect.
    }

    @Override
    public CollisionAction getCollisionAction() {
        return collisionAction;
    }

    @Override
    public void setCollisionAction(CollisionAction action) {
        if (action == null) {
            throw new IllegalArgumentException("collisionAction must not be null");
        }
        this.collisionAction = action;
    }
}
