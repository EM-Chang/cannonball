package com.nhnacademy.games.breakout.studyLab;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.games.breakout.BreakoutWorld;
import com.nhnacademy.games.breakout.LevelManager;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class BreakoutGame extends Application {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int INITIAL_LIVES = 3;

    private BreakoutWorld world;
    private LevelManager levelManager;
    private GameState gameState = GameState.MENU;
    private int score = 0;
    private int lives = INITIAL_LIVES;
    private int level = 1;

    public static void main(String[] args) {
        launch(args);
    }

    public BreakoutGame() {
        levelManager = new LevelManager();
        initializeGame();
    }

    public enum GameState {
        MENU,
        PLAYING,
        PAUSED,
        GAME_OVER,
        LEVEL_COMPLETE
    }

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        GraphicsContext graphicsContext = canvas.getGraphicsContext2D();
        RenderContext drawingContext = new GraphicsContextAdapter(graphicsContext);

        if (levelManager == null) {
            levelManager = new LevelManager();
        }
        if (world == null) {
            initializeGame();
        }

        canvas.setOnMouseMoved(this::handleMouseMove);
        canvas.setOnMouseClicked(this::handleMouseClick);

        Scene scene = new Scene(new Pane(canvas), WIDTH, HEIGHT);
        scene.setOnKeyPressed(this::handleKeyPress);

        AnimationTimer gameLoop = new AnimationTimer() {
            private long lastTime = 0;

            @Override
            public void handle(long now) {
                if (lastTime == 0) {
                    lastTime = now;
                    return;
                }
                double deltaTime = (now - lastTime) / 1_000_000_000.0;
                lastTime = now;

                updateGame(deltaTime);
                render(drawingContext);
            }
        };
        gameLoop.start();

        stage.setTitle("Breakout Game");
        stage.setScene(scene);
        stage.show();
    }

    void initializeGame() {
        world = new BreakoutWorld(WIDTH, HEIGHT);
        world.createWalls();
        loadLevel(level);
        lives = INITIAL_LIVES;
        score = 0;
        gameState = GameState.MENU;
    }

    void loadLevel(int levelNumber) {
        LevelManager.LevelConfig config = levelManager.getLevelConfig(levelNumber);
        world.createLevel(config);
        world.createPaddle((WIDTH / 2.0) - 50, HEIGHT - 50);
        world.createBall(WIDTH / 2.0, HEIGHT - 100);
    }

    public void updateGame(double deltaTime) {
        if (gameState != GameState.PLAYING) {
            return;
        }

        world.update(deltaTime);
        world.removeBallsBelow(HEIGHT + 50);
        score = world.getScore();

        checkGameConditions();
    }

    public void checkGameConditions() {
        if (world.getBalls().isEmpty()) {
            lives--;
            if (lives <= 0) {
                gameState = GameState.GAME_OVER;
            } else {
                world.createBall(WIDTH / 2.0, HEIGHT - 100);
            }
        }

        if (world.getBricks().isEmpty()) {
            level++;
            if (level > levelManager.getLevelCount()) {
                gameState = GameState.GAME_OVER;
            } else {
                gameState = GameState.LEVEL_COMPLETE;
            }
        }
    }

    private void handleMouseMove(MouseEvent e) {
        if (world.getPaddle() != null) {
            world.getPaddle().setTargetX(e.getX());
        }
    }

    private void handleMouseClick(MouseEvent e) {
        if (gameState == GameState.PLAYING) {
            world.launchBall();
        }
    }

    private void handleKeyPress(KeyEvent e) {
        switch (e.getCode()) {
            case SPACE -> {
                if (gameState == GameState.MENU) {
                    gameState = GameState.PLAYING;
                } else if (gameState == GameState.LEVEL_COMPLETE) {
                    loadLevel(level);
                    gameState = GameState.PLAYING;
                }
            }
            case P -> {
                if (gameState == GameState.PLAYING) {
                    gameState = GameState.PAUSED;
                } else if (gameState == GameState.PAUSED) {
                    gameState = GameState.PLAYING;
                }
            }
            case R -> {
                if (gameState == GameState.GAME_OVER) {
                    level = 1;
                    initializeGame();
                }
            }
            default -> {
                // no-op
            }
        }
    }

    private void render(RenderContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, WIDTH, HEIGHT);

        world.paint(gc);
        renderUI(gc);
    }

    private void renderUI(RenderContext gc) {
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(16));
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("Score: " + score, 10, 20);
        gc.fillText("Lives: " + lives, WIDTH - 90, 20);
        gc.fillText("Level: " + level, (WIDTH / 2.0) - 30, 20);

        if (gameState == GameState.MENU) {
            gc.setFont(Font.font(32));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("BREAKOUT", WIDTH / 2.0, HEIGHT / 2.0 - 50);
            gc.setFont(Font.font(18));
            gc.fillText("Press SPACE to Start", WIDTH / 2.0, HEIGHT / 2.0 + 20);
        } else if (gameState == GameState.PAUSED) {
            gc.setFont(Font.font(32));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("PAUSED", WIDTH / 2.0, HEIGHT / 2.0);
        } else if (gameState == GameState.GAME_OVER) {
            gc.setFont(Font.font(32));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("GAME OVER", WIDTH / 2.0, HEIGHT / 2.0 - 20);
            gc.setFont(Font.font(18));
            gc.fillText("Final Score: " + score, WIDTH / 2.0, HEIGHT / 2.0 + 20);
            gc.fillText("Press R to Restart", WIDTH / 2.0, HEIGHT / 2.0 + 50);
        } else if (gameState == GameState.LEVEL_COMPLETE) {
            gc.setFont(Font.font(28));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("LEVEL COMPLETE", WIDTH / 2.0, HEIGHT / 2.0 - 10);
            gc.setFont(Font.font(18));
            gc.fillText("Press SPACE for Next Level", WIDTH / 2.0, HEIGHT / 2.0 + 30);
        }
    }

    public GameState getGameState() {
        return gameState;
    }

    public int getLives() {
        return lives;
    }

    public int getScore() {
        return score;
    }

    public int getLevel() {
        return level;
    }

    public BreakoutWorld getWorld() {
        return world;
    }

    public void startGame() {
        if (gameState == GameState.MENU || gameState == GameState.LEVEL_COMPLETE) {
            gameState = GameState.PLAYING;
        }
    }

    public void pauseGame() {
        if (gameState == GameState.PLAYING) {
            gameState = GameState.PAUSED;
        }
    }

    public void resumeGame() {
        if (gameState == GameState.PAUSED) {
            gameState = GameState.PLAYING;
        }
    }

    public void loseLife() {
        if (gameState == GameState.GAME_OVER) {
            return;
        }
        lives--;
        if (lives <= 0) {
            gameState = GameState.GAME_OVER;
        } else if (gameState == GameState.MENU) {
            gameState = GameState.PLAYING;
        }
    }

    void setWorldForTest(BreakoutWorld world) {
        if (world == null) {
            throw new IllegalArgumentException("world must not be null");
        }
        this.world = world;
    }
}
