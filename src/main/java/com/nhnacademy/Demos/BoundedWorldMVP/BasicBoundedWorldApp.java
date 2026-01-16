package com.nhnacademy.Demos.BoundedWorldMVP;

import com.nhnacademy.common.world.Balls.BoundedBall;
import com.nhnacademy.common.world.BoundedWorld;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import java.util.Random;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class BasicBoundedWorldApp extends Application {
    private static final int WORLD_WIDTH = 800;
    private static final int WORLD_HEIGHT = 600;

    private BoundedWorld world;
    private Canvas canvas;
    private RenderContext drawingContext;

    public static void main(String[] args) {
        launch(args);
    }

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

        GameLoop timer = new GameLoop(world, new GameLoop.FrameCallbacks() {
            @Override
            public void onBeforeUpdate(double deltaTime) {
            }

            @Override
            public void onAfterUpdate() {
                world.draw(drawingContext);
            }
        });
        timer.start();

        Scene scene = new Scene(new Pane(canvas), WORLD_WIDTH, WORLD_HEIGHT);
        primaryStage.setTitle("Basic Bounded World Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

}
