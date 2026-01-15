package com.nhnacademy.games.cannonPlay;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.render.DrawingContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.common.world.Cannon;
import com.nhnacademy.common.world.CannonGameWorld;
import com.nhnacademy.common.world.Level;
import com.nhnacademy.common.world.staticForWorld.StaticObject;
import com.nhnacademy.common.world.staticForWorld.Target;
import com.nhnacademy.common.world.TargetType;
import java.util.ArrayList;
import java.util.List;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class CannonGame extends Application {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final double ANGLE_STEP = Math.toRadians(2);
    private static final double POWER_STEP = 20;

    private double viewWidth = WIDTH;
    private double viewHeight = HEIGHT;

    private CannonGameWorld world;
    private Stage primaryStage;
    private Timeline gameLoop;
    private Canvas canvas;
    private DrawingContext drawingContext;
    private boolean paused;

    private Slider powerSlider;
    private Label angleLabel;
    private Label statusLabel;
    private ComboBox<CannonGameWorld.GameMode> modeComboBox;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        showMainMenu();
        primaryStage.setTitle("Cannon Game");
        primaryStage.show();
    }

    private void showMainMenu() {
        Label title = new Label("Cannon Game");
        title.setStyle("-fx-font-size: 28px;");

        Button startButton = new Button("Start Game");
        startButton.setOnAction(event -> startGame());

        Button levelButton = new Button("Level Select");
        levelButton.setOnAction(event -> showLevelSelect());

        Button settingsButton = new Button("Settings");
        settingsButton.setOnAction(event -> showSettings());

        Button exitButton = new Button("Exit");
        exitButton.setOnAction(event -> Platform.exit());

        VBox menu = new VBox(12, title, startButton, levelButton, settingsButton, exitButton);
        menu.setAlignment(Pos.CENTER);

        Scene scene = new Scene(menu, WIDTH, HEIGHT);
        primaryStage.setScene(scene);
    }

    private void showLevelSelect() {
        Label label = new Label("Level Select");
        Button back = new Button("Back");
        back.setOnAction(event -> showMainMenu());
        VBox root = new VBox(12, label, back);
        root.setAlignment(Pos.CENTER);
        primaryStage.setScene(new Scene(root, WIDTH, HEIGHT));
    }

    private void showSettings() {
        Label label = new Label("Settings");
        Button back = new Button("Back");
        back.setOnAction(event -> showMainMenu());
        VBox root = new VBox(12, label, back);
        root.setAlignment(Pos.CENTER);
        primaryStage.setScene(new Scene(root, WIDTH, HEIGHT));
    }

    private void startGame() {
        BorderPane root = createGameRoot(WIDTH, HEIGHT);
        Scene scene = new Scene(root, viewWidth, viewHeight);
        attachInputHandlers(scene);
        primaryStage.setScene(scene);
        if (gameLoop != null) {
            gameLoop.playFromStart();
        }
    }

    public BorderPane createGameRoot(double width, double height) {
        viewWidth = width;
        viewHeight = height;
        world = new CannonGameWorld();
        world.loadLevel(createDefaultLevel(getSelectedMode()));

        canvas = new Canvas(viewWidth, viewHeight);
        drawingContext = new GraphicsContextAdapter(canvas.getGraphicsContext2D());

        BorderPane root = new BorderPane();
        root.setCenter(canvas);
        root.setBottom(createControlPanel());
        root.setTop(world.createUiPanel());

        createGameLoop();
        if (gameLoop != null) {
            gameLoop.playFromStart();
        }
        return root;
    }

    public CannonGameWorld getWorld() {
        return world;
    }

    public void attachInputHandlers(Scene scene) {
        setupInputHandlers(scene);
    }

    private void setupInputHandlers(Scene scene) {
        canvas.setOnMousePressed(event -> world.getCannon().startCharging());
        canvas.setOnMouseReleased(event -> {
            world.getCannon().stopCharging();
            world.fire();
        });
        canvas.setOnMouseMoved(event -> {
            Cannon cannon = world.getCannon();
            double dx = event.getX() - cannon.getX();
            double dy = event.getY() - cannon.getY();
            if (dx <= 0) {
                return;
            }
            double angle = Math.atan2(dy, dx);
            cannon.setAngle(angle);
            updateAngleLabel();
        });
        scene.setOnKeyPressed(event -> handleKeyPress(event.getCode()));
    }

    private HBox createControlPanel() {
        modeComboBox = new ComboBox<>();
        modeComboBox.getItems().addAll(CannonGameWorld.GameMode.values());
        modeComboBox.setValue(CannonGameWorld.GameMode.CLASSIC);
        modeComboBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && world != null) {
                world.loadLevel(createDefaultLevel(newVal));
                updateAngleLabel();
            }
        });

        powerSlider = new Slider(100, 1000, 300);
        powerSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (world != null && world.getCannon() != null) {
                world.getCannon().setPower(newVal.doubleValue());
            }
        });

        angleLabel = new Label("Angle: 0 deg");
        statusLabel = new Label("Status: Playing");
        Button fireButton = new Button("Fire");
        fireButton.setOnAction(event -> world.fire());

        HBox panel = new HBox(10,
                new Label("Mode"), modeComboBox,
                new Label("Power"), powerSlider,
                angleLabel,
                statusLabel,
                fireButton
        );
        panel.setAlignment(Pos.CENTER_LEFT);
        panel.setStyle("-fx-padding: 8;");
        return panel;
    }

    private void handleKeyPress(KeyCode code) {
        Cannon cannon = world.getCannon();
        switch (code) {
            case UP -> cannon.adjustAngle(-ANGLE_STEP);
            case DOWN -> cannon.adjustAngle(ANGLE_STEP);
            case LEFT -> cannon.setPower(cannon.getPower() - POWER_STEP);
            case RIGHT -> cannon.setPower(cannon.getPower() + POWER_STEP);
            case SPACE -> world.fire();
            case ESCAPE -> paused = !paused;
            default -> {
                // no-op
            }
        }
        updateAngleLabel();
        updateStatusLabel();
    }

    private void createGameLoop() {
        final long[] lastTime = {System.nanoTime()};
        gameLoop = new Timeline(new KeyFrame(Duration.millis(16), event -> {
            long now = System.nanoTime();
            double deltaTime = (now - lastTime[0]) / 1_000_000_000.0;
            lastTime[0] = now;

            if (!paused) {
                world.update(deltaTime);
            }
            drawingContext.setFill(Color.BLACK);
            drawingContext.fillRect(0, 0, viewWidth, viewHeight);
            world.render(drawingContext);
            renderStatusOverlay();
        }));
        gameLoop.setCycleCount(Timeline.INDEFINITE);
    }

    private void updateAngleLabel() {
        double degrees = Math.toDegrees(world.getCannon().getAngle());
        angleLabel.setText(String.format("Angle: %.1f deg", degrees));
    }

    private void updateStatusLabel() {
        if (statusLabel != null) {
            statusLabel.setText(paused ? "Status: Paused" : "Status: Playing");
        }
    }

    private void renderStatusOverlay() {
        if (!paused) {
            return;
        }
        drawingContext.setFill(Color.color(1, 1, 1, 0.8));
        drawingContext.setFont(Font.font(28));
        drawingContext.setTextAlign(TextAlignment.CENTER);
        drawingContext.fillText("PAUSED", viewWidth / 2.0, viewHeight / 2.0);
        drawingContext.setTextAlign(TextAlignment.LEFT);
    }

    private CannonGameWorld.GameMode getSelectedMode() {
        return modeComboBox == null ? CannonGameWorld.GameMode.CLASSIC : modeComboBox.getValue();
    }

    private Level createDefaultLevel(CannonGameWorld.GameMode mode) {
        Cannon cannon = new Cannon(100, viewHeight - 80);
        List<Target> targets = new ArrayList<>();
        targets.add(new Target(500, 450, 60, 40, TargetType.WOODEN));
        targets.add(new Target(600, 400, 60, 40, TargetType.STONE));
        targets.add(new Target(700, 350, 60, 40, TargetType.TNT));

        List<StaticObject> obstacles = new ArrayList<>();
        CannonGameWorld.GameMode selected = mode == null ? CannonGameWorld.GameMode.CLASSIC : mode;
        return new Level(1, selected, 10, cannon, targets, obstacles);
    }
}
