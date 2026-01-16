package com.nhnacademy.games.breakout;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class BreakoutInputHandler {
    private final BreakoutGame game;

    public BreakoutInputHandler(BreakoutGame game) {
        if (game == null) {
            throw new IllegalArgumentException("game must not be null");
        }
        this.game = game;
    }

    public void attachTo(Canvas canvas, Scene scene) {
        if (canvas == null || scene == null) {
            throw new IllegalArgumentException("canvas and scene must not be null");
        }
        canvas.setOnMouseMoved(this::handleMouseMove);
        canvas.setOnMouseClicked(this::handleMouseClick);
        scene.setOnKeyPressed(this::handleKeyPress);
    }

    private void handleMouseMove(MouseEvent e) {
        BreakoutWorld world = game.getWorld();
        if (world != null && world.getPaddle() != null) {
            world.getPaddle().setTargetX(e.getX());
        }
    }

    private void handleMouseClick(MouseEvent e) {
        if (game.getGameState() == BreakoutGame.GameState.PLAYING) {
            BreakoutWorld world = game.getWorld();
            if (world != null) {
                world.launchBall();
            }
        }
    }

    private void handleKeyPress(KeyEvent e) {
        switch (e.getCode()) {
            case SPACE -> {
                if (game.getGameState() == BreakoutGame.GameState.MENU) {
                    startGame();
                } else if (game.getGameState() == BreakoutGame.GameState.LEVEL_COMPLETE) {
                    game.loadLevel(game.getLevel());
                    startGame();
                }
            }
            case P -> {
                if (game.getGameState() == BreakoutGame.GameState.PLAYING) {
                    pauseGame();
                } else if (game.getGameState() == BreakoutGame.GameState.PAUSED) {
                    resumeGame();
                }
            }
            case R -> {
                if (game.getGameState() == BreakoutGame.GameState.GAME_OVER) {
                    resetToFirstLevel();
                }
            }
            default -> {
                // no-op
            }
        }
    }

    public void startGame() {
        if (game.getGameState() == BreakoutGame.GameState.MENU
                || game.getGameState() == BreakoutGame.GameState.LEVEL_COMPLETE) {
            game.setGameState(BreakoutGame.GameState.PLAYING);
        }
    }

    public void pauseGame() {
        if (game.getGameState() == BreakoutGame.GameState.PLAYING) {
            game.setGameState(BreakoutGame.GameState.PAUSED);
        }
    }

    public void resumeGame() {
        if (game.getGameState() == BreakoutGame.GameState.PAUSED) {
            game.setGameState(BreakoutGame.GameState.PLAYING);
        }
    }

    public void resetToFirstLevel() {
        game.setLevel(1);
        game.initializeGame();
    }
}
