package com.nhnacademy.games.SmallDemo;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.common.world.Balls.PaintableBall;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PaintableBallDrawDemo extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        RenderContext drawingContext = new GraphicsContextAdapter(gc);

        // 배경 그리기
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, 800, 600);

        // 여러 공 생성 및 그리기
        PaintableBall ball1 = new PaintableBall(100, 100, 50, Color.RED);
        PaintableBall ball2 = new PaintableBall(250, 150, 30, Color.BLUE);
        PaintableBall ball3 = new PaintableBall(400, 200, 70, Color.GREEN);

        ball1.draw(drawingContext);
        ball2.draw(drawingContext);
        ball3.draw(drawingContext);

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);
        stage.setTitle("PaintableBall Draw Test");
        stage.setScene(scene);
        stage.show();
    }

}
