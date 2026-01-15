package com.nhnacademy.games.SmallDemo;

import com.nhnacademy.common.externalEffect.PhysicsWorld;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.physics.Material;
import com.nhnacademy.common.render.DrawingContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.common.world.PhysicsBall;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class PhysicsDemo extends Application {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final double BALL_MIN_RADIUS = 10;
    private static final double BALL_MAX_RADIUS = 30;

    private final PhysicsWorld physicsWorld = new PhysicsWorld();
    private final List<PhysicsBall> balls = new ArrayList<>();
    private final Random random = new Random();

    private Slider gravitySlider;
    private Slider windAngleSlider;
    private Slider windStrengthSlider;
    private ChoiceBox<Material> materialChoice;
    private DrawingContext drawingContext;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        drawingContext = new GraphicsContextAdapter(canvas.getGraphicsContext2D());

        BorderPane root = new BorderPane();
        root.setCenter(canvas);
        root.setRight(createControls());

        setupListeners();

        AnimationTimer timer = new AnimationTimer() {
            private long lastTime = 0;

            @Override
            public void handle(long now) {
                if (lastTime == 0) {
                    lastTime = now;
                    return;
                }
                double deltaTime = (now - lastTime) / 1_000_000_000.0;
                lastTime = now;

                physicsWorld.update(deltaTime);
                handleBounds();
                render();
            }
        };
        timer.start();

        stage.setTitle("Physics Demo");
        stage.setScene(new Scene(root, WIDTH + 260, HEIGHT));
        stage.show();
    }

    private VBox createControls() {
        gravitySlider = new Slider(0, 1000, 500);
        windAngleSlider = new Slider(0, 360, 0);
        windStrengthSlider = new Slider(0, 200, 0);

        materialChoice = new ChoiceBox<>();
        materialChoice.getItems().addAll(Material.values());
        materialChoice.setValue(Material.RUBBER);

        Button spawnButton = new Button("Create Ball");
        spawnButton.setOnAction(event -> createBall());

        VBox controls = new VBox(10,
                new Label("Gravity"),
                gravitySlider,
                new Label("Wind Angle"),
                windAngleSlider,
                new Label("Wind Strength"),
                windStrengthSlider,
                new Label("Material"),
                materialChoice,
                spawnButton
        );
        controls.setPrefWidth(240);
        controls.setStyle("-fx-padding: 10;");
        return controls;
    }

    private void setupListeners() {
        gravitySlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            double gravity = newVal.doubleValue();
            physicsWorld.getGravity().setGravity(gravity);
            physicsWorld.setGravityEnabled(gravity > 0);
        });

        windAngleSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateWind());
        windStrengthSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateWind());
    }

    private void updateWind() {
        double angleRad = Math.toRadians(windAngleSlider.getValue());
        double speed = windStrengthSlider.getValue();
        Vector2D windVelocity = new Vector2D(Math.cos(angleRad), Math.sin(angleRad)).multiply(speed);
        physicsWorld.getWind().setWindVelocity(windVelocity);
        physicsWorld.setWindEnabled(speed > 0);
    }

    private void createBall() {
        double x = 50 + (random.nextDouble() * 700);
        double y = 50;
        double radius = BALL_MIN_RADIUS + (random.nextDouble() * (BALL_MAX_RADIUS - BALL_MIN_RADIUS));
        Material material = materialChoice.getValue();

        PhysicsBall ball = new PhysicsBall(x, y, radius, material.getRestitution());
        double vx = (random.nextDouble() * 300) - 150;
        double vy = random.nextDouble() * 200;
        ball.setVelocity(new Vector2D(vx, vy));

        balls.add(ball);
        physicsWorld.addObject(ball);
    }

    private void handleBounds() {
        for (PhysicsBall ball : balls) {
            double radius = ball.getRadius();
            double x = ball.getX();
            double y = ball.getY();
            Vector2D velocity = ball.getVelocity();
            double vx = velocity.getX();
            double vy = velocity.getY();
            double restitution = ball.getRestitution();

            if (x - radius < 0) {
                x = radius;
                vx = Math.abs(vx) * restitution;
            } else if (x + radius > WIDTH) {
                x = WIDTH - radius;
                vx = -Math.abs(vx) * restitution;
            }

            if (y - radius < 0) {
                y = radius;
                vy = Math.abs(vy) * restitution;
            } else if (y + radius > HEIGHT) {
                y = HEIGHT - radius;
                vy = -Math.abs(vy) * restitution;
            }

            ball.setVelocity(new Vector2D(vx, vy));
            ball.moveTo(new Point(x, y));
        }
    }

    private void render() {
        drawingContext.setFill(Color.BLACK);
        drawingContext.fillRect(0, 0, WIDTH, HEIGHT);
        for (PhysicsBall ball : balls) {
            ball.paint(drawingContext);
        }
    }
}
