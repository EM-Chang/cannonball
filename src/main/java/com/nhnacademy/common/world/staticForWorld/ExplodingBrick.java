package com.nhnacademy.common.world.staticForWorld;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Exploding;
import javafx.scene.paint.Color;

public class ExplodingBrick extends SimpleBrick implements Exploding {
    private final double explosionRadius;
    private final int explosionDamage;

    public ExplodingBrick(double x, double y, double width, double height,
                          Color color, int points, double explosionRadius, int explosionDamage) {
        super(x, y, width, height, color, points);
        if (explosionRadius <= 0) {
            throw new IllegalArgumentException("explosionRadius must be > 0");
        }
        if (explosionDamage <= 0) {
            throw new IllegalArgumentException("explosionDamage must be > 0");
        }
        this.explosionRadius = explosionRadius;
        this.explosionDamage = explosionDamage;
    }

    @Override
    public double getExplosionRadius() {
        return explosionRadius;
    }

    @Override
    public int getExplosionDamage() {
        return explosionDamage;
    }
}
