package com.nhnacademy.Demos.SmallDemo;

import com.nhnacademy.games.breakout.BreakoutPaddle;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.BreakoutGameContext;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.PowerUpProvider.PowerUpType;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.common.world.Balls.PowerUp;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class PowerUpDemo extends Application {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private final List<PowerUp> powerUps = new ArrayList<>();
    private BreakoutPaddle paddle;
    private final BreakoutGameContext noopGame = new BreakoutGameContext() {
        @Override
        public void expandPaddle(double factor, double duration) {
            // no-op
        }

        @Override
        public void createMultiBalls() {
            // no-op
        }

        @Override
        public void addLife() {
            // no-op
        }

        @Override
        public void enableLaser(double duration) {
            // no-op
        }

        @Override
        public void slowBall(double duration) {
            // no-op
        }

        @Override
        public void enableStickyPaddle(double duration) {
            // no-op
        }
    };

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

        powerUps.add(new PowerUp(100, 0, PowerUpType.WIDER_PADDLE));
        powerUps.add(new PowerUp(300, 0, PowerUpType.MULTI_BALL));
        powerUps.add(new PowerUp(500, 0, PowerUpType.EXTRA_LIFE));
        powerUps.add(new PowerUp(700, 0, PowerUpType.SLOW_BALL));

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

                for (PowerUp powerUp : powerUps) {
                    powerUp.move(deltaTime);
                    if (!powerUp.isCollected()
                            && powerUp.getBounds().intersects(paddle.getBounds())) {
                        powerUp.applyEffect(noopGame);
                        System.out.println("Collected: " + powerUp.getType());
                    }
                }

                draw(drawingContext);
            }
        };
        timer.start();

        stage.setTitle("PowerUp Demo");
        stage.setScene(new Scene(new Pane(canvas), WIDTH, HEIGHT));
        stage.show();
    }

    private void draw(RenderContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, WIDTH, HEIGHT);
        paddle.paint(gc);
        for (PowerUp powerUp : powerUps) {
            powerUp.paint(gc);
        }
    }
}
