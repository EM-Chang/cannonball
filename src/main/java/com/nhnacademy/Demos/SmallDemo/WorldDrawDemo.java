package com.nhnacademy.Demos.SmallDemo;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.common.world.Balls.PaintableBall;
import com.nhnacademy.common.world.World;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class WorldDrawDemo extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        RenderContext drawingContext = new GraphicsContextAdapter(gc);

        // World 생성 및 공 추가
        World world = new World(800, 600);
        world.add(new PaintableBall(100, 100, 40, Color.RED));
        world.add(new PaintableBall(300, 200, 60, Color.BLUE));
        world.add(new PaintableBall(500, 300, 30, Color.GREEN));
        world.add(new PaintableBall(200, 400, 50, Color.ORANGE));
        world.add(new PaintableBall(600, 150, 45, Color.PURPLE));

        // World 그리기
        world.draw(drawingContext);
        log.info("WorldDrawDemo rendered with {} balls", world.getBallCount());

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);
        stage.setTitle("World Draw Test - " + world.getBallCount() + " balls");
        stage.setScene(scene);
        stage.show();
    }
}
