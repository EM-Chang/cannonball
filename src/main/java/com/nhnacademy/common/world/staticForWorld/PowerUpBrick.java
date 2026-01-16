package com.nhnacademy.common.world.staticForWorld;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.PowerUpProvider;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.PowerUpProvider.PowerUpType;
import java.util.Random;
import javafx.scene.paint.Color;

public class PowerUpBrick extends SimpleBrick implements PowerUpProvider {
    private final PowerUpType powerUpType;
    private final double dropChance;
    private final Random random = new Random();

    public PowerUpBrick(double x, double y, double width, double height,
                        Color color, int points, PowerUpType powerUpType, double dropChance) {
        super(x, y, width, height, color, points);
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
