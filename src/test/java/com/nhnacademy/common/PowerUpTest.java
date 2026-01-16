package com.nhnacademy.common;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.BreakoutGameContext;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.PowerUpProvider.PowerUpType;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.Balls.PowerUp;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PowerUpTest {

    @Test
    void testPowerUpCreation() {
        PowerUp powerUp = new PowerUp(100, 100, PowerUpType.WIDER_PADDLE);

        assertEquals(PowerUpType.WIDER_PADDLE, powerUp.getType());
        Vector2D velocity = powerUp.getVelocity();
        assertEquals(0, velocity.getX(), 0.01);
        assertEquals(100, velocity.getY(), 0.01);
        assertFalse(powerUp.isCollected());
    }

    @Test
    void testFallMovement() {
        PowerUp powerUp = new PowerUp(100, 100, PowerUpType.WIDER_PADDLE);

        powerUp.move(1.0);

        Point center = powerUp.getCenter();
        assertEquals(100, center.getX(), 0.01);
        assertEquals(200, center.getY(), 0.01);
    }

    @Test
    void testCollectOnPaddleCollision() {
        PowerUp powerUp = new PowerUp(0, 0, PowerUpType.EXTRA_LIFE);
        TestBreakoutGameContext game = new TestBreakoutGameContext();

        assertFalse(powerUp.isCollected());
        powerUp.applyEffect(game);
        assertTrue(powerUp.isCollected());
    }

    @Test
    void testWiderPaddleEffect() {
        PowerUp powerUp = new PowerUp(0, 0, PowerUpType.WIDER_PADDLE);
        TestBreakoutGameContext game = new TestBreakoutGameContext();

        powerUp.applyEffect(game);

        assertEquals(1, game.expandCalls);
        assertEquals(1.5, game.expandFactor, 0.001);
        assertEquals(PowerUpType.WIDER_PADDLE.getDuration(), game.expandDuration, 0.001);
    }

    @Test
    void testExtraLifeEffect() {
        PowerUp powerUp = new PowerUp(0, 0, PowerUpType.EXTRA_LIFE);
        TestBreakoutGameContext game = new TestBreakoutGameContext();

        powerUp.applyEffect(game);

        assertEquals(1, game.lifeCalls);
    }

    private static class TestBreakoutGameContext implements BreakoutGameContext {
        private int expandCalls;
        private double expandFactor;
        private double expandDuration;
        private int lifeCalls;

        @Override
        public void expandPaddle(double factor, double duration) {
            expandCalls++;
            expandFactor = factor;
            expandDuration = duration;
        }

        @Override
        public void createMultiBalls() {
            // not needed for tests
        }

        @Override
        public void addLife() {
            lifeCalls++;
        }

        @Override
        public void enableLaser(double duration) {
            // not needed for tests
        }

        @Override
        public void slowBall(double duration) {
            // not needed for tests
        }

        @Override
        public void enableStickyPaddle(double duration) {
            // not needed for tests
        }
    }
}
