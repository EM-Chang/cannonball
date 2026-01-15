package com.nhnacademy.common.world;

import javafx.scene.paint.Color;

public enum ProjectileType {
    NORMAL(Color.WHITE, 1.0, 50, 0.6),
    HEAVY(Color.GRAY, 2.0, 70, 0.4),
    EXPLOSIVE(Color.RED, 1.0, 100, 0.6),
    SCATTER(Color.BLUE, 0.8, 30, 0.5),
    BOUNCY(Color.GREEN, 1.0, 40, 0.9);

    private final Color color;
    private final double massMultiplier;
    private final double explosionRadius;
    private final double restitution;

    ProjectileType(Color color, double massMultiplier, double explosionRadius, double restitution) {
        this.color = color;
        this.massMultiplier = massMultiplier;
        this.explosionRadius = explosionRadius;
        this.restitution = restitution;
    }

    public Color getColor() {
        return color;
    }

    public double getMassMultiplier() {
        return massMultiplier;
    }

    public double getExplosionRadius() {
        return explosionRadius;
    }

    public double getRestitution() {
        return restitution;
    }
}
