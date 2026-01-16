package com.nhnacademy.common.studyLab;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.PowerUpProvider;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.PowerUpProvider.PowerUpType;
import com.nhnacademy.common.world.Balls.PaintableBall;
import com.nhnacademy.common.world.staticForWorld.MultiHitBrick;
import com.nhnacademy.games.breakout.BreakoutWorld;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javafx.scene.paint.Color;

public class BossBrick extends MultiHitBrick implements PowerUpProvider {
    private int phase = 1;
    private final List<PaintableBall> projectiles = new ArrayList<>();
    private final PowerUpType powerUpType;
    private final double dropChance;
    private final Random random = new Random();

    public BossBrick(double x, double y, double width, double height, Color color,
                     int points, int maxHitPoints, PowerUpType powerUpType, double dropChance) {
        super(x, y, width, height, color, points, maxHitPoints);
        if (powerUpType == null) {
            throw new IllegalArgumentException("powerUpType must not be null");
        }
        if (dropChance < 0 || dropChance > 1) {
            throw new IllegalArgumentException("dropChance must be between 0 and 1");
        }
        this.powerUpType = powerUpType;
        this.dropChance = dropChance;
    }

    @Override
    public void hit(int damage) {
        super.hit(damage);
        if (getHitPoints() < (getMaxHitPoints() / 2) && phase == 1) {
            phase = 2;
            // pattern change hook
        }
    }

    public void attack(BreakoutWorld world) {
        if (world == null) {
            throw new IllegalArgumentException("world must not be null");
        }
        if (random.nextDouble() < 0.01) {
            double x = getX() + (getWidth() / 2.0);
            double y = getY() + getHeight();
            PaintableBall projectile = new PaintableBall(x, y, 5, Color.RED);
            projectiles.add(projectile);
        }
    }

    public List<PaintableBall> getProjectiles() {
        return new ArrayList<>(projectiles);
    }

    public int getPhase() {
        return phase;
    }

    @Override
    public boolean shouldDropPowerUp() {
        if (dropChance >= 1) {
            return true;
        }
        if (dropChance <= 0) {
            return false;
        }
        return random.nextDouble() <= dropChance;
    }

    @Override
    public PowerUpType getPowerUpType() {
        return powerUpType;
    }
}
