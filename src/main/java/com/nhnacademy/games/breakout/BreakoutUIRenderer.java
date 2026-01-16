package com.nhnacademy.games.breakout;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class BreakoutUIRenderer {
    public void renderUI(RenderContext gc, BreakoutGame game, double width, double height) {
        if (gc == null || game == null) {
            throw new IllegalArgumentException("gc and game must not be null");
        }
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(16));
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("Score: " + game.getScore(), 10, 20);
        gc.fillText("Lives: " + game.getLives(), width - 90, 20);
        gc.fillText("Level: " + game.getLevel(), (width / 2.0) - 30, 20);

        if (game.getGameState() == BreakoutGame.GameState.MENU) {
            gc.setFont(Font.font(32));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("BREAKOUT", width / 2.0, height / 2.0 - 50);
            gc.setFont(Font.font(18));
            gc.fillText("Press SPACE to Start", width / 2.0, height / 2.0 + 20);
        } else if (game.getGameState() == BreakoutGame.GameState.PAUSED) {
            gc.setFont(Font.font(32));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("PAUSED", width / 2.0, height / 2.0);
        } else if (game.getGameState() == BreakoutGame.GameState.GAME_OVER) {
            gc.setFont(Font.font(32));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("GAME OVER", width / 2.0, height / 2.0 - 20);
            gc.setFont(Font.font(18));
            gc.fillText("Final Score: " + game.getScore(), width / 2.0, height / 2.0 + 20);
            gc.fillText("Press R to Restart", width / 2.0, height / 2.0 + 50);
        } else if (game.getGameState() == BreakoutGame.GameState.LEVEL_COMPLETE) {
            gc.setFont(Font.font(28));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("LEVEL COMPLETE", width / 2.0, height / 2.0 - 10);
            gc.setFont(Font.font(18));
            gc.fillText("Press SPACE for Next Level", width / 2.0, height / 2.0 + 30);
        }
    }
}
