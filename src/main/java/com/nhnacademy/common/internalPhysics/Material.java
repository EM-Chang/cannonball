package com.nhnacademy.common.internalPhysics;

public enum Material {
    RUBBER(0.9),
    STEEL(0.8),
    WOOD(0.6),
    GLASS(0.7),
    CLAY(0.2),
    SUPER_BALL(0.95);

    private final double restitution;
    // coefficient of restitution = bounciness

    Material(double restitution) {
        this.restitution = restitution;
    }

    public double getRestitution() {
        return restitution;
    }
}
