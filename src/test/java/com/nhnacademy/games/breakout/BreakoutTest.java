package com.nhnacademy.games.breakout;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.BreakoutGameContext;
import com.nhnacademy.games.breakout.BreakoutGame.GameState;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.PowerUpProvider.PowerUpType;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.Balls.PowerUp;
import com.nhnacademy.common.world.staticForWorld.SimpleBrick;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BreakoutTest {

    @Test
    void testPaddleToBallCollision() {
        BreakoutWorld world = new BreakoutWorld(800, 600);
        BreakoutPaddle paddle = new BreakoutPaddle(new Point(400, 550), 100, 20, Color.BLUE, 0.1);
        world.setPaddle(paddle);

        com.nhnacademy.common.world.Balls.Ball ball = new com.nhnacademy.common.world.Balls.Ball(450, 545, 10);
        ball.setVelocity(new Vector2D(0, 100));
        world.addBall(ball);

        world.handleCollisions();

        assertTrue(ball.getVelocity().getY() < 0);
    }

    @Test
    void testBrickDestruction() {
        BreakoutWorld world = new BreakoutWorld(800, 600);
        SimpleBrick brick = new SimpleBrick(100, 100, 70, 20, Color.RED, 10);
        world.addBrick(brick);

        com.nhnacademy.common.world.Balls.Ball ball = new com.nhnacademy.common.world.Balls.Ball(135, 110, 10);
        ball.setVelocity(new Vector2D(0, -100));
        world.addBall(ball);

        world.handleCollisions();

        assertTrue(brick.isBroken());
        assertEquals(10, world.getScore());
    }

    @Test
    void testPowerUpEffect() {
        PowerUp powerUp = new PowerUp(0, 0, PowerUpType.WIDER_PADDLE);
        TestBreakoutGameContext game = new TestBreakoutGameContext();

        powerUp.applyEffect(game);

        assertEquals(1.5, game.expandFactor, 0.001);
        assertEquals(1, game.expandCalls);
    }

    @Test
    void testGameStateTransitions() {
        com.nhnacademy.games.breakout.BreakoutGame game = new com.nhnacademy.games.breakout.BreakoutGame();
        BreakoutInputHandler input = new BreakoutInputHandler(game);

        assertEquals(GameState.MENU, game.getGameState());

        input.startGame();
        assertEquals(GameState.PLAYING, game.getGameState());

        input.pauseGame();
        assertEquals(GameState.PAUSED, game.getGameState());

        for (int i = 0; i < 3; i++) {
            game.loseLife();
        }
        assertEquals(GameState.GAME_OVER, game.getGameState());
    }

    private static class TestBreakoutGameContext implements BreakoutGameContext {
        private int expandCalls;
        private double expandFactor;

        @Override
        public void expandPaddle(double factor, double duration) {
            expandCalls++;
            expandFactor = factor;
        }

        @Override
        public void createMultiBalls() {
            // no-op
        }

        @Override
        public void addLife() {
            // no-op
        }

        @Override
        public void enableLaser(double duration) {
            // no-op
        }

        @Override
        public void slowBall(double duration) {
            // no-op
        }

        @Override
        public void enableStickyPaddle(double duration) {
            // no-op
        }
    }
}
