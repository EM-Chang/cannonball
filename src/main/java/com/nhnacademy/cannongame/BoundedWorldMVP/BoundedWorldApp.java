package com.nhnacademy.cannongame.BoundedWorldMVP;

import com.nhnacademy.common.BoundedBall;
import com.nhnacademy.common.BoundedWorld;
import com.nhnacademy.common.DrawingContext;
import com.nhnacademy.common.GraphicsContextAdapter;
import com.nhnacademy.common.Point;
import com.nhnacademy.common.Vector2D;
import java.util.Random;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class BoundedWorldApp extends Application {
    private static final int WORLD_WIDTH = 800;
    private static final int WORLD_HEIGHT = 600;

    private BoundedWorld world;
    private Canvas canvas;
    private DrawingContext drawingContext;

    @Override
    public void start(Stage primaryStage) {
        world = new BoundedWorld(WORLD_WIDTH, WORLD_HEIGHT);
        canvas = new Canvas(WORLD_WIDTH, WORLD_HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        drawingContext = new GraphicsContextAdapter(gc);

        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            BoundedBall ball = new BoundedBall(
                    new Point(100 + i * 120, 300),
                    15 + random.nextInt(15),
                    Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble())
            );
            ball.setVelocity(new Vector2D(
                    random.nextDouble(-100, 100),
                    random.nextDouble(-100, 100)
            ));
            world.add(ball);
        }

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

                world.update(deltaTime);
                world.draw(drawingContext);
            }
        };
        timer.start();

        Scene scene = new Scene(new Pane(canvas), WORLD_WIDTH, WORLD_HEIGHT);
        primaryStage.setTitle("Bounded World Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
