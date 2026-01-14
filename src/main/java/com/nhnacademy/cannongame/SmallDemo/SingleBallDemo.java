package com.nhnacademy.cannongame.SmallDemo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class SingleBallDemo extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(Color.RED);
        gc.fillOval(350, 250, 100, 100);

        StackPane root = new StackPane();

        root.getChildren().add(canvas);

        Scene scene = new Scene(root, 800, 600);

        stage.setTitle("My First JavaFX Game");
        stage.setScene(scene);
        stage.show();
    }
}
