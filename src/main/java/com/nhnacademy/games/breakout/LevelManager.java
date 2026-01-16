package com.nhnacademy.games.breakout;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Breakable;
import com.nhnacademy.common.world.staticForWorld.ExplodingBrick;
import com.nhnacademy.common.world.staticForWorld.MultiHitBrick;
import com.nhnacademy.common.world.staticForWorld.PowerUpBrick;
import com.nhnacademy.common.world.staticForWorld.SimpleBrick;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LevelManager {
    public static class LevelConfig {
        private final String name;
        private final int rows;
        private final int cols;
        private final double ballSpeedMultiplier;
        private final Map<Class<? extends Breakable>, Double> brickProbabilities;

        public LevelConfig(String name, int rows, int cols, double speedMult) {
            if (name == null || name.isEmpty()) {
                throw new IllegalArgumentException("name must not be null or empty");
            }
            if (rows <= 0 || cols <= 0) {
                throw new IllegalArgumentException("rows and cols must be > 0");
            }
            if (speedMult <= 0) {
                throw new IllegalArgumentException("speedMult must be > 0");
            }
            this.name = name;
            this.rows = rows;
            this.cols = cols;
            this.ballSpeedMultiplier = speedMult;
            this.brickProbabilities = new HashMap<>();
        }

        public void addBrickProbability(Class<? extends Breakable> type, double prob) {
            if (type == null) {
                throw new IllegalArgumentException("type must not be null");
            }
            if (prob < 0) {
                throw new IllegalArgumentException("prob must be >= 0");
            }
            brickProbabilities.put(type, prob);
        }

        public String getName() {
            return name;
        }

        public int getRows() {
            return rows;
        }

        public int getCols() {
            return cols;
        }

        public double getBallSpeedMultiplier() {
            return ballSpeedMultiplier;
        }

        public Map<Class<? extends Breakable>, Double> getBrickProbabilities() {
            return new HashMap<>(brickProbabilities);
        }
    }

    private final List<LevelConfig> levels = new ArrayList<>();
    private int currentLevel = 0;

    public LevelManager() {
        initializeLevels();
    }

    private void initializeLevels() {
        LevelConfig level1 = new LevelConfig("시작", 5, 10, 1.0);
        level1.addBrickProbability(SimpleBrick.class, 0.9);
        level1.addBrickProbability(PowerUpBrick.class, 0.1);
        levels.add(level1);

        LevelConfig level2 = new LevelConfig("도전", 6, 10, 1.2);
        level2.addBrickProbability(SimpleBrick.class, 0.6);
        level2.addBrickProbability(MultiHitBrick.class, 0.3);
        level2.addBrickProbability(PowerUpBrick.class, 0.1);
        levels.add(level2);

        LevelConfig level3 = new LevelConfig("폭발", 7, 11, 1.3);
        level3.addBrickProbability(SimpleBrick.class, 0.5);
        level3.addBrickProbability(MultiHitBrick.class, 0.2);
        level3.addBrickProbability(ExplodingBrick.class, 0.2);
        level3.addBrickProbability(PowerUpBrick.class, 0.1);
        levels.add(level3);
    }

    public int getCurrentLevel() {
        return currentLevel + 1;
    }

    public int getLevelCount() {
        return levels.size();
    }

    public LevelConfig getCurrentLevelConfig() {
        if (levels.isEmpty()) {
            throw new IllegalStateException("levels not initialized");
        }
        return levels.get(currentLevel);
    }

    public LevelConfig getLevelConfig(int levelNumber) {
        if (levelNumber <= 0 || levelNumber > levels.size()) {
            throw new IllegalArgumentException("levelNumber out of range");
        }
        return levels.get(levelNumber - 1);
    }

    public Class<? extends Breakable> selectBrickType(LevelConfig config) {
        if (config == null) {
            throw new IllegalArgumentException("config must not be null");
        }
        double random = Math.random();
        double cumulative = 0;

        for (Map.Entry<Class<? extends Breakable>, Double> entry :
                config.getBrickProbabilities().entrySet()) {
            cumulative += entry.getValue();
            if (random < cumulative) {
                return entry.getKey();
            }
        }

        return SimpleBrick.class;
    }

    public LevelConfig nextLevel() {
        if (currentLevel + 1 < levels.size()) {
            currentLevel++;
        }
        return levels.get(currentLevel);
    }
}
