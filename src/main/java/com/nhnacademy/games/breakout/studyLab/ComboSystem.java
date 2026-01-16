package com.nhnacademy.games.breakout.studyLab;

public class ComboSystem {
    private static final long COMBO_TIMEOUT_MS = 2000;

    private int comboCount = 0;
    private long lastHitTime = 0;

    public int addHit() {
        long now = System.currentTimeMillis();
        if (now - lastHitTime > COMBO_TIMEOUT_MS) {
            comboCount = 0;
        }
        comboCount++;
        lastHitTime = now;
        return comboCount;
    }

    public int getMultiplier() {
        if (comboCount >= 10) {
            return 4;
        }
        if (comboCount >= 5) {
            return 2;
        }
        return 1;
    }
}
