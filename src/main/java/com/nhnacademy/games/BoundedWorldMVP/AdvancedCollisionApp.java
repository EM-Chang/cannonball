package com.nhnacademy.games.BoundedWorldMVP;

import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.BoundedBall;
import com.nhnacademy.common.world.BoundedWorld;
import com.nhnacademy.common.render.DrawingContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.common.world.entityForWorld.MovableBall;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import java.util.Random;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class AdvancedCollisionApp extends Application {
    private static final int WORLD_WIDTH = 800;
    private static final int WORLD_HEIGHT = 600;
    private static final int MIN_BALL_COUNT = 1;
    private static final int MAX_BALL_COUNT = 20;
    private static final int INITIAL_BALL_COUNT = 5;
    private static final double GRAVITY = 500;
    private static final int MIN_RADIUS = 10;
    private static final int MAX_RADIUS = 29;
    private static final int MIN_VELOCITY = -150;
    private static final int MAX_VELOCITY = 150;
    private static final int SPAWN_PADDING = 50;

    private BoundedWorld world;
    private Canvas canvas;
    private DrawingContext drawingContext;
    private CheckBox gravityCheckbox;
    private Slider ballCountSlider;
    private boolean gravityEnabled = false;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        world = new BoundedWorld(WORLD_WIDTH, WORLD_HEIGHT);
        canvas = new Canvas(WORLD_WIDTH, WORLD_HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        drawingContext = new GraphicsContextAdapter(gc);

        gravityCheckbox = new CheckBox("중력 활성화");
        gravityCheckbox.setOnAction(e -> gravityEnabled = gravityCheckbox.isSelected());

        ballCountSlider = new Slider(MIN_BALL_COUNT, MAX_BALL_COUNT, INITIAL_BALL_COUNT);
        ballCountSlider.setShowTickLabels(true);
        ballCountSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            createBalls(newVal.intValue());
        });

        HBox controls = new HBox(10, gravityCheckbox, new Label("공 개수:"), ballCountSlider);
        controls.setPadding(new Insets(10));

        VBox root = new VBox(controls, canvas);

        createBalls(INITIAL_BALL_COUNT);

        GameLoop timer = new GameLoop(world, new GameLoop.FrameCallbacks() {
            @Override
            public void onBeforeUpdate(double deltaTime) {
                applyGravity(deltaTime);
            }

            @Override
            public void onAfterUpdate() {
                render();
            }
        });
        timer.start();

        Scene scene = new Scene(root);
        primaryStage.setTitle("Advanced Collision Simulation");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // createBalls repopulates the world based on the value from ballCountSlider)
    private void createBalls(int count) {
        world.clear();
        Random random = new Random();
        for (int i = 0; i < count; i++) {
            BoundedBall ball = new BoundedBall(
                    new Point(randomIntBetween(SPAWN_PADDING, WORLD_WIDTH - SPAWN_PADDING, random),
                            randomIntBetween(SPAWN_PADDING, WORLD_HEIGHT - SPAWN_PADDING, random)),
                    randomIntBetween(MIN_RADIUS, MAX_RADIUS, random),
                    Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble()));
            ball.setVelocity(new Vector2D(
                    randomIntBetween(MIN_VELOCITY, MAX_VELOCITY, random),
                    randomIntBetween(MIN_VELOCITY, MAX_VELOCITY, random)));
            world.add(ball);
        }
    }

    private void applyGravity(double deltaTime) {
        if (!gravityEnabled) {
            return;
        }
        for (Ball ball : world.getBalls()) {
            if (ball instanceof MovableBall) {
                MovableBall movable = (MovableBall) ball;
                double newDy = movable.getVelocity().getY() + GRAVITY * deltaTime;
                movable.setVelocity(new Vector2D(movable.getVelocity().getX(), newDy));
            }
        }
    }

    private void render() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, WORLD_WIDTH, WORLD_HEIGHT);
        world.draw(drawingContext);
    }

    private static int randomIntBetween(int minInclusive, int maxInclusive, Random random) {
        return minInclusive + random.nextInt(maxInclusive - minInclusive + 1);
    }

}
