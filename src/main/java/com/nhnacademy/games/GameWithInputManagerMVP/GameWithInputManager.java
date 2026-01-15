package com.nhnacademy.games.GameWithInputManagerMVP;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class GameWithInputManager extends Application {
    private final InputManager input = new InputManager();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);

        input.attachToScene(scene);

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (input.isKeyJustPressed(KeyCode.SPACE)) {
                    System.out.println("점프! (한 번만 출력)");
                } else if (!input.getJustPressedKeys().isEmpty()) {
                    input.getJustPressedKeys()
                            .forEach(code -> System.out.println("입력 키: " + code.getName()));
                }

                if (input.isKeyPressed(KeyCode.RIGHT)) {
                    System.out.println("오른쪽 이동 중...");
                }

                if (input.isMouseJustPressed()) {
                    System.out.println("클릭: " + input.getMouseX() + ", " + input.getMouseY());
                }

                gc.clearRect(0, 0, 800, 600);
                gc.setFill(Color.BLACK);
                gc.fillOval(input.getMouseX() - 5, input.getMouseY() - 5, 10, 10);

                input.update();
            }
        };
        timer.start();

        stage.setScene(scene);
        stage.show();
    }
}
