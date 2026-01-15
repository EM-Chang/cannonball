package com.nhnacademy.common.externalEffect;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class NoiseGenerator {
    private final Random random;
    private final Map<Long, Double> cache = new HashMap<>();

    public NoiseGenerator() {
        this(new Random());
    }

    public NoiseGenerator(long seed) {
        this(new Random(seed));
    }

    private NoiseGenerator(Random random) {
        this.random = random;
    }

    public double getValue(double t) {
        long t0 = (long) Math.floor(t);
        long t1 = t0 + 1;
        double localT = t - t0;
        double v0 = getOrGenerate(t0);
        double v1 = getOrGenerate(t1);
        double smooth = smoothstep(localT);
        return lerp(v0, v1, smooth);
    }

    private double smoothstep(double t) {
        return t * t * (3 - (2 * t));
    }

    private double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }

    private double getOrGenerate(long key) {
        return cache.computeIfAbsent(key, k -> (random.nextDouble() * 2.0) - 1.0);
    }
}
