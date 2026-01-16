package com.nhnacademy.games.breakout;

import com.nhnacademy.games.breakout.studyLab.BreakoutGame;

import com.nhnacademy.common.world.staticForWorld.SimpleBrick;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BreakoutGameTest {

    @Test
    void testGameStateTransitions() {
        BreakoutGame game = new BreakoutGame();

        assertEquals(BreakoutGame.GameState.MENU, game.getGameState());

        game.startGame();
        assertEquals(BreakoutGame.GameState.PLAYING, game.getGameState());

        game.pauseGame();
        assertEquals(BreakoutGame.GameState.PAUSED, game.getGameState());

        game.resumeGame();
        assertEquals(BreakoutGame.GameState.PLAYING, game.getGameState());
    }

    @Test
    void testLoseLife() {
        BreakoutGame game = new BreakoutGame();
        game.startGame();

        assertEquals(3, game.getLives());

        game.loseLife();
        assertEquals(2, game.getLives());
        assertEquals(BreakoutGame.GameState.PLAYING, game.getGameState());

        game.loseLife();
        game.loseLife();
        assertEquals(0, game.getLives());
        assertEquals(BreakoutGame.GameState.GAME_OVER, game.getGameState());
    }

    @Test
    void testGameOver() {
        BreakoutGame game = new BreakoutGame();
        game.startGame();

        game.loseLife();
        game.loseLife();
        game.loseLife();

        assertEquals(BreakoutGame.GameState.GAME_OVER, game.getGameState());
    }

    @Test
    void testLevelComplete() {
        BreakoutGame game = new BreakoutGame();
        game.startGame();

        game.getWorld().clearBricks();
        game.checkGameConditions();

        assertEquals(BreakoutGame.GameState.LEVEL_COMPLETE, game.getGameState());
        assertEquals(2, game.getLevel());
    }

    @Test
    void testScoreAccumulation() {
        BreakoutGame game = new BreakoutGame();
        SimpleBrick brick = new SimpleBrick(0, 0, 10, 10, Color.BLUE, 25);

        game.getWorld().handleBrickDestruction(brick);
        game.startGame();
        game.updateGame(0);

        assertEquals(25, game.getScore());
    }
}
