package com.nhnacademy.Demos.SmallDemo;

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
public class CollisionVisualDemo extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        RenderContext drawingContext = new GraphicsContextAdapter(gc);

        // 배경
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, 800, 600);

        // 공 생성
        PaintableBall ball1 = new PaintableBall(200, 200, 60, Color.RED);
        PaintableBall ball2 = new PaintableBall(280, 200, 50, Color.BLUE); // 충돌
        PaintableBall ball3 = new PaintableBall(500, 200, 40, Color.GREEN); // 충돌 아님

        // 공 그리기
        ball1.draw(drawingContext);
        ball2.draw(drawingContext);
        ball3.draw(drawingContext);

        // 충돌 상태 텍스트 표시
        gc.setFill(Color.BLACK);
        gc.fillText("ball1 vs ball2: " + ball1.isColliding(ball2), 50, 400);
        gc.fillText("ball1 vs ball3: " + ball1.isColliding(ball3), 50, 420);
        gc.fillText("ball2 vs ball3: " + ball2.isColliding(ball3), 50, 440);
        log.info("Collision results: b1-b2={}, b1-b3={}, b2-b3={}",
                ball1.isColliding(ball2),
                ball1.isColliding(ball3),
                ball2.isColliding(ball3));

        Pane root = new Pane(canvas);
        stage.setScene(new Scene(root));
        stage.setTitle("Collision Detection Demo");
        stage.show();
    }

}
