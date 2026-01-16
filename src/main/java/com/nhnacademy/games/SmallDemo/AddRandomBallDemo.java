package com.nhnacademy.games.SmallDemo;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.common.world.Balls.PaintableBall;
import com.nhnacademy.common.world.World;
import java.util.Random;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AddRandomBallDemo extends Application {
    private static final int WORLD_WIDTH = 800;
    private static final int WORLD_HEIGHT = 600;
    private static final int INITIAL_BALL_COUNT = 5;
    private static final int MIN_RADIUS = 15;
    private static final int MAX_RADIUS = 60;
    private static final Color[] COLORS = {
            Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE, Color.PURPLE
    };

    private final Random random = new Random();
    private World world;
    private RenderContext drawingContext;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(WORLD_WIDTH, WORLD_HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        drawingContext = new GraphicsContextAdapter(gc);

        world = new World(WORLD_WIDTH, WORLD_HEIGHT);
        createRandomBalls(INITIAL_BALL_COUNT);
        log.info("Initialized world with {} balls", world.getBallCount());

        canvas.addEventHandler(MouseEvent.MOUSE_CLICKED, this::handleMouseClick);

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);
        stage.setTitle("AddRandomBallDemo");
        stage.setScene(scene);
        stage.show();

        draw();
    }

    private void createRandomBalls(int count) {
        for (int i = 0; i < count; i++) {
            PaintableBall ball = createRandomBall();
            world.add(ball);
        }
    }

    private void handleMouseClick(MouseEvent event) {
        double radius = randomRadius();
        Color color = randomColor();
        PaintableBall ball = new PaintableBall(event.getX(), event.getY(), radius, color);
        try {
            world.add(ball);
        } catch (IllegalArgumentException ignored) {
            log.info("Ignored click at ({}, {}) because ball would be out of bounds",
                    event.getX(), event.getY());
            return;
        }
        log.info("Added ball at ({}, {}) with radius {}", event.getX(), event.getY(), radius);
        draw();
    }

    private void draw() {
        world.draw(drawingContext);
    }

    private PaintableBall createRandomBall() {
        double radius = randomRadius();
        double x = randomCenterX(radius);
        double y = randomCenterY(radius);
        Color color = randomColor();
        return new PaintableBall(x, y, radius, color);
    }

    private double randomRadius() {
        return MIN_RADIUS + random.nextDouble() * (MAX_RADIUS - MIN_RADIUS);
    }

    private double randomCenterX(double radius) {
        // Returns a random center x so the entire ball stays within the world width.
        return radius + random.nextDouble() * (WORLD_WIDTH - (radius * 2));
    }

    private double randomCenterY(double radius) {
        // Returns a random center y so the entire ball stays within the world height.
        return radius + random.nextDouble() * (WORLD_HEIGHT - (radius * 2));
    }

    private Color randomColor() {
        return COLORS[random.nextInt(COLORS.length)];
    }
}
