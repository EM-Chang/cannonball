package com.nhnacademy.common.behaviorcontracts;

public interface PowerUpProvider {
    boolean shouldDropPowerUp();
    PowerUpType getPowerUpType();
}
