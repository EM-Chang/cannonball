package com.nhnacademy.cannongame.BoundedWorldMVP;

import com.nhnacademy.common.Ball;
import com.nhnacademy.common.BoundedBall;
import com.nhnacademy.common.BoundedWorld;
import com.nhnacademy.common.DrawingContext;
import com.nhnacademy.common.GraphicsContextAdapter;
import com.nhnacademy.common.MovableBall;
import com.nhnacademy.common.Point;
import com.nhnacademy.common.Vector2D;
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
    private static final double GRAVITY = 500;

    private BoundedWorld world;
    private Canvas canvas;
    private DrawingContext drawingContext;
    private CheckBox gravityCheckbox;
    private Slider ballCountSlider;
    private boolean gravityEnabled = false;

    @Override
    public void start(Stage primaryStage) {
        world = new BoundedWorld(800, 600);
        canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        drawingContext = new GraphicsContextAdapter(gc);

        gravityCheckbox = new CheckBox("중력 활성화");
        gravityCheckbox.setOnAction(e -> gravityEnabled = gravityCheckbox.isSelected());

        ballCountSlider = new Slider(1, 20, 5);
        ballCountSlider.setShowTickLabels(true);
        ballCountSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            createBalls(newVal.intValue());
        });

        HBox controls = new HBox(10, gravityCheckbox, new Label("공 개수:"), ballCountSlider);
        controls.setPadding(new Insets(10));

        VBox root = new VBox(controls, canvas);

        createBalls(5);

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

    private void createBalls(int count) {
        world.clear();
        Random random = new Random();
        for (int i = 0; i < count; i++) {
            BoundedBall ball = new BoundedBall(
                    new Point(50 + random.nextInt(700), 50 + random.nextInt(500)),
                    10 + random.nextInt(20),
                    Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble())
            );
            ball.setVelocity(new Vector2D(
                    -150 + random.nextInt(300),
                    -150 + random.nextInt(300)
            ));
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
        gc.fillRect(0, 0, 800, 600);
        world.draw(drawingContext);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
