package com.nhnacademy.games.SimpleWorldMVP;

import com.nhnacademy.common.behaviorcontracts.CollisionAction;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.MovableBox;
import com.nhnacademy.common.world.entityForWorld.PaintableBall;
import com.nhnacademy.common.world.SimpleWorld;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class SimpleWorldApp extends Application {
    private static final int WORLD_WIDTH = 800;
    private static final int WORLD_HEIGHT = 600;

    private SimpleWorld world;
    private Canvas canvas;

    @Override
    public void start(Stage primaryStage) {
        world = new SimpleWorld(WORLD_WIDTH, WORLD_HEIGHT);
        canvas = new Canvas(WORLD_WIDTH, WORLD_HEIGHT);

        PaintableBall ball = new PaintableBall(new Point(400, 300), 20, Color.RED);
        ball.setVelocity(new Vector2D(150, 100));
        ball.setCollisionAction(CollisionAction.BOUNCE);
        world.addObject(ball);

        MovableBox box = new MovableBox(new Point(200, 200), 40, 30,
                Color.BLUE, CollisionAction.BOUNCE, new Vector2D(-80, 120));
        world.addObject(box);

        GameLoop gameLoop = new GameLoop(world, canvas.getGraphicsContext2D());
        gameLoop.start();

        Scene scene = new Scene(new Pane(canvas), WORLD_WIDTH, WORLD_HEIGHT);
        primaryStage.setTitle("Simple World Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
