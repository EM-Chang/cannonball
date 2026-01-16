package com.nhnacademy.games.MovableWorldMVP;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.common.world.MovableWorld;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MovableWorldApp extends Application {

    private static final int WORLD_WIDTH = 800;
    private static final int WORLD_HEIGHT = 600;
    private static final int INITIAL_BALL_COUNT = 10;
    private static final double LAUNCH_SPEED = 250;
    private static final double GRAVITY = 200;
    private static final double FRICTION = 0.6;
    private static final int MAX_TRAIL_POINTS = 50;
    private static final int MIN_RADIUS = 10;
    private static final int MAX_RADIUS = 30;

    private MovableWorld world;
    private Canvas canvas;
    private RenderContext drawingContext;
    private GraphicsContext graphicsContext;
    private Label fpsLabel;
    private Label countLabel;
    private BallSpawner spawner;
    private PhysicsEngine physicsEngine;
    private TrailVisualizer trailVisualizer;
    private boolean paused = false;

    private GameLoop gameLoop;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        world = new MovableWorld(WORLD_WIDTH, WORLD_HEIGHT);

        canvas = new Canvas(WORLD_WIDTH, WORLD_HEIGHT);
        graphicsContext = canvas.getGraphicsContext2D();
        drawingContext = new GraphicsContextAdapter(graphicsContext);

        fpsLabel = new Label("FPS: 0");
        countLabel = new Label("Balls: 0");

        trailVisualizer = new TrailVisualizer(MAX_TRAIL_POINTS, LAUNCH_SPEED);
        spawner = new BallSpawner(WORLD_WIDTH, WORLD_HEIGHT, MIN_RADIUS, MAX_RADIUS,
                LAUNCH_SPEED, world, trailVisualizer);
        physicsEngine = new PhysicsEngine(GRAVITY, FRICTION);

        spawner.createMovingBalls(INITIAL_BALL_COUNT);
        updateBallCountLabel();

        // Spawn a new ball toward the mouse click position.
        canvas.setOnMouseClicked(event -> handleMouseClick(event.getX(), event.getY()));

        gameLoop = new GameLoop(world, physicsEngine, trailVisualizer, drawingContext,
                graphicsContext, fpsLabel, countLabel);
        gameLoop.start();

        VBox root = new VBox(fpsLabel, countLabel, new Pane(canvas));
        Scene scene = new Scene(root);
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case SPACE -> {
                    paused = !paused;
                    gameLoop.setPaused(paused);
                }
                default -> {
                    // no-op
                }
            }
        });
        stage.setTitle("MovableWorld");
        stage.setScene(scene);
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.show();
    }

    private void handleMouseClick(double x, double y) {
        if (spawner.spawnFromCenterToward(x, y)) {
            updateBallCountLabel();
        }
    }

    private void updateBallCountLabel() {
        countLabel.setText("Balls: " + world.getBallCount());
    }

}
