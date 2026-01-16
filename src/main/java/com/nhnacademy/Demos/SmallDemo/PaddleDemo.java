package com.nhnacademy.Demos.SmallDemo;

import com.nhnacademy.games.breakout.BreakoutPaddle;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.common.world.Balls.PaintableBall;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class PaddleDemo extends Application {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private BreakoutPaddle paddle;
    private PaintableBall ball;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        RenderContext drawingContext = new GraphicsContextAdapter(gc);

        paddle = new BreakoutPaddle(new Point(350, 550), 100, 20, Color.BLUE, 0.1);
        paddle.setBounds(0, WIDTH);

        ball = new PaintableBall(new Point(400, 300), 10, Color.WHITE);
        ball.setVelocity(new Vector2D(200, 200));

        canvas.setOnMouseMoved(e -> paddle.setTargetX(e.getX()));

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

                paddle.move(deltaTime);
                ball.move(deltaTime);

                if (ball.getBounds().intersects(paddle.getBounds())) {
                    double angle = paddle.calculateReflectionAngle(ball);
                    double speed = ball.getVelocity().magnitude();
                    ball.setVelocity(new Vector2D(
                            speed * Math.sin(angle),
                            -Math.abs(speed * Math.cos(angle))
                    ));
                }

                draw(drawingContext);
            }
        };
        timer.start();

        stage.setTitle("Paddle Demo");
        stage.setScene(new Scene(new Pane(canvas), WIDTH, HEIGHT));
        stage.show();
    }

    private void draw(RenderContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, WIDTH, HEIGHT);
        paddle.paint(gc);
        ball.paint(gc);
    }
}
