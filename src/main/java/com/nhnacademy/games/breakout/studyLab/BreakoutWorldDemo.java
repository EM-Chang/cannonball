package com.nhnacademy.games.breakout.studyLab;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.games.breakout.BreakoutWorld;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class BreakoutWorldDemo extends Application {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private BreakoutWorld world;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        RenderContext drawingContext = new GraphicsContextAdapter(gc);

        world = new BreakoutWorld(WIDTH, HEIGHT);
        world.createWalls();
        world.createLevel(1);
        world.createPaddle(350, 550);
        world.createBall(400, 400);

        canvas.setOnMouseMoved(e -> world.getPaddle().setTargetX(e.getX()));
        canvas.setOnMouseClicked(e -> world.launchBall());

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

                drawingContext.setFill(Color.BLACK);
                drawingContext.fillRect(0, 0, WIDTH, HEIGHT);
                world.paint(drawingContext);

                drawingContext.setFill(Color.WHITE);
                drawingContext.setFont(Font.font(14));
                drawingContext.fillText("Score: " + world.getScore(), 10, 20);
            }
        };
        timer.start();

        stage.setTitle("Breakout World Demo");
        stage.setScene(new Scene(new Pane(canvas), WIDTH, HEIGHT));
        stage.show();
    }
}
