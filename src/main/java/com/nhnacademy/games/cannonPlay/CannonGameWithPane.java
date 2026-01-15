package com.nhnacademy.games.cannonPlay;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CannonGameWithPane extends Application {
    private static final double CANNON_WIDTH = 800;
    private static final double CANNON_HEIGHT = 600;
    private static final double PANE_WIDTH = 400;
    private static final double PANE_HEIGHT = 600;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        CannonGame cannonGame = new CannonGame();
        BorderPane cannonRoot = cannonGame.createGameRoot(CANNON_WIDTH, CANNON_HEIGHT);

        ExternalEffectControls controls = new ExternalEffectControls();
        VBox controlsPane = controls.createControlsPane(cannonGame.getWorld(), PANE_WIDTH);
        controlsPane.setMinSize(PANE_WIDTH, PANE_HEIGHT);
        controlsPane.setStyle("-fx-background-color: white;");

        SplitPane splitPane = new SplitPane(cannonRoot, controlsPane);
        splitPane.setDividerPositions(0.5);

        Scene scene = new Scene(splitPane, CANNON_WIDTH + PANE_WIDTH, Math.max(CANNON_HEIGHT, PANE_HEIGHT));
        cannonGame.attachInputHandlers(scene);

        stage.setTitle("Cannon Game + External Effects Panel");
        stage.setScene(scene);
        stage.show();
    }
}
