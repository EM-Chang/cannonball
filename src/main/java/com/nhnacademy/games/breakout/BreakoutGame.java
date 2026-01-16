package com.nhnacademy.games.breakout;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import lombok.Getter;

public class BreakoutGame extends Application {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int INITIAL_LIVES = 3;

    @Getter
    private BreakoutWorld world;
    private LevelManager levelManager;
    @Getter
    private GameState gameState = GameState.MENU;
    @Getter
    private int score = 0;
    @Getter
    private int lives = INITIAL_LIVES;
    @Getter
    private int level = 1;
    private final BreakoutUIRenderer uiRenderer = new BreakoutUIRenderer();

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

        Scene scene = new Scene(new Pane(canvas), WIDTH, HEIGHT);
        BreakoutInputHandler inputHandler = new BreakoutInputHandler(this);
        inputHandler.attachTo(canvas, scene);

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

    private void render(RenderContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, WIDTH, HEIGHT);

        world.paint(gc);
        uiRenderer.renderUI(gc, this, WIDTH, HEIGHT);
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

    void setGameState(GameState state) {
        if (state == null) {
            throw new IllegalArgumentException("state must not be null");
        }
        this.gameState = state;
    }

    void setLevel(int level) {
        if (level < 1) {
            throw new IllegalArgumentException("level must be >= 1");
        }
        this.level = level;
    }
}
