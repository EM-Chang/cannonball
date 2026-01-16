package com.nhnacademy.games.breakout;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Breakable;
import com.nhnacademy.common.world.staticForWorld.ExplodingBrick;
import com.nhnacademy.common.world.staticForWorld.MultiHitBrick;
import com.nhnacademy.common.world.staticForWorld.PowerUpBrick;
import com.nhnacademy.common.world.staticForWorld.SimpleBrick;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LevelManagerTest {

    @Test
    void testLevelConfigCreation() {
        LevelManager manager = new LevelManager();

        LevelManager.LevelConfig config = manager.getLevelConfig(1);

        assertEquals("시작", config.getName());
        assertEquals(5, config.getRows());
        assertEquals(10, config.getCols());
        assertEquals(1.0, config.getBallSpeedMultiplier(), 0.0001);
        assertTrue(config.getBrickProbabilities().containsKey(SimpleBrick.class));
        assertTrue(config.getBrickProbabilities().containsKey(PowerUpBrick.class));
    }

    @Test
    void testBrickProbabilities() {
        LevelManager manager = new LevelManager();
        LevelManager.LevelConfig config = manager.getLevelConfig(1);

        double sum = 0;
        for (double prob : config.getBrickProbabilities().values()) {
            sum += prob;
        }

        assertEquals(1.0, sum, 0.0001);
    }

    @Test
    void testSelectBrickType() {
        LevelManager manager = new LevelManager();
        LevelManager.LevelConfig config = manager.getLevelConfig(1);

        Map<Class<? extends Breakable>, Integer> counts = new HashMap<>();
        int iterations = 10000;

        for (int i = 0; i < iterations; i++) {
            Class<? extends Breakable> type = manager.selectBrickType(config);
            counts.merge(type, 1, Integer::sum);
        }

        double simpleRatio = counts.getOrDefault(SimpleBrick.class, 0) / (double) iterations;
        double powerUpRatio = counts.getOrDefault(PowerUpBrick.class, 0) / (double) iterations;

        assertEquals(0.9, simpleRatio, 0.05);
        assertEquals(0.1, powerUpRatio, 0.05);
    }

    @Test
    void testLevelProgression() {
        LevelManager manager = new LevelManager();

        assertEquals(1, manager.getCurrentLevel());
        manager.nextLevel();
        assertEquals(2, manager.getCurrentLevel());
        manager.nextLevel();
        assertEquals(3, manager.getCurrentLevel());
    }

    @Test
    void testDifficultyIncrease() {
        LevelManager manager = new LevelManager();

        LevelManager.LevelConfig level1 = manager.getLevelConfig(1);
        LevelManager.LevelConfig level2 = manager.getLevelConfig(2);
        LevelManager.LevelConfig level3 = manager.getLevelConfig(3);

        assertTrue(level2.getBallSpeedMultiplier() > level1.getBallSpeedMultiplier());
        assertTrue(level3.getBallSpeedMultiplier() > level2.getBallSpeedMultiplier());

        assertTrue(level2.getRows() >= level1.getRows());
        assertTrue(level3.getRows() >= level2.getRows());

        assertTrue(level3.getBrickProbabilities().containsKey(ExplodingBrick.class));
        assertTrue(level2.getBrickProbabilities().containsKey(MultiHitBrick.class));
    }
}
