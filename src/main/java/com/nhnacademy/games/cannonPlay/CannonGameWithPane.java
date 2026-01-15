package com.nhnacademy.games.cannonPlay;

import com.nhnacademy.common.world.Level;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.SplitPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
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
        VBox effectsPane = controls.createControlsPane(cannonGame.getWorld(), PANE_WIDTH);
        effectsPane.setMinSize(PANE_WIDTH, PANE_HEIGHT);

        LevelDesigner designer = new LevelDesigner((int) CANNON_WIDTH, (int) CANNON_HEIGHT);
        VBox levelPane = createLevelPane(designer, cannonGame);
        levelPane.setMinSize(PANE_WIDTH, PANE_HEIGHT);

        ScrollPane effectsScroll = new ScrollPane(effectsPane);
        effectsScroll.setFitToWidth(true);
        effectsScroll.setStyle("-fx-background-color: white;");

        Tab effectsTab = new Tab("Effects", effectsScroll);
        effectsTab.setClosable(false);
        Tab levelsTab = new Tab("Levels", levelPane);
        levelsTab.setClosable(false);

        TabPane tabPane = new TabPane(effectsTab, levelsTab);
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabPane.setStyle("-fx-background-color: white;");

        VBox rightPanel = new VBox(tabPane);
        rightPanel.setStyle("-fx-background-color: white;");

        SplitPane splitPane = new SplitPane(cannonRoot, rightPanel);
        splitPane.setDividerPositions(0.5);

        Scene scene = new Scene(splitPane, CANNON_WIDTH + PANE_WIDTH, Math.max(CANNON_HEIGHT, PANE_HEIGHT));
        cannonGame.attachInputHandlers(scene);

        stage.setTitle("Cannon Game + External Effects Panel");
        stage.setScene(scene);
        stage.show();
    }

    private VBox createLevelPane(LevelDesigner designer, CannonGame cannonGame) {
        Button defaultButton = new Button("Default");
        Button pyramidButton = new Button("Pyramid");
        Button archButton = new Button("Arch");
        Button towerButton = new Button("Tower");
        Button dominoButton = new Button("Domino");
        Button puzzleButton = new Button("Puzzle");

        defaultButton.setOnAction(event -> cannonGame.startDefaultLevel());
        pyramidButton.setOnAction(event -> applyLevel(cannonGame, designer.createPyramidLevel(1)));
        archButton.setOnAction(event -> applyLevel(cannonGame, designer.createArchLevel(1)));
        towerButton.setOnAction(event -> applyLevel(cannonGame, designer.createTowerLevel(1)));
        dominoButton.setOnAction(event -> applyLevel(cannonGame, designer.createDominoLevel(1)));
        puzzleButton.setOnAction(event -> applyLevel(cannonGame, designer.createPuzzleLevel(1)));

        defaultButton.setMaxWidth(Double.MAX_VALUE);
        pyramidButton.setMaxWidth(Double.MAX_VALUE);
        archButton.setMaxWidth(Double.MAX_VALUE);
        towerButton.setMaxWidth(Double.MAX_VALUE);
        dominoButton.setMaxWidth(Double.MAX_VALUE);
        puzzleButton.setMaxWidth(Double.MAX_VALUE);

        VBox pane = new VBox(10, defaultButton, pyramidButton, archButton, towerButton, dominoButton, puzzleButton);
        pane.setAlignment(Pos.TOP_LEFT);
        pane.setStyle("-fx-padding: 16;");
        return pane;
    }

    private void applyLevel(CannonGame cannonGame, Level level) {
        cannonGame.loadLevel(level);
    }
}
