package com.nhnacademy.games.cannonPlay;

import com.nhnacademy.common.externalEffect.PhysicsWorld;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.physics.Material;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ExternalEffectControls {
    private Slider gravitySlider;
    private Slider windAngleSlider;
    private Slider windStrengthSlider;
    private ChoiceBox<Material> materialChoice;
    private boolean listenersInitialized;
    private PhysicsWorld controlledWorld;

    public VBox createControlsPane(PhysicsWorld targetWorld, double width) {
        controlledWorld = targetWorld;

        gravitySlider = new Slider(0, 1000, 500);
        gravitySlider.setShowTickLabels(true);
        gravitySlider.setShowTickMarks(true);
        gravitySlider.setMajorTickUnit(250);
        gravitySlider.setMinorTickCount(4);
        windAngleSlider = new Slider(0, 360, 0);
        windAngleSlider.setShowTickLabels(true);
        windAngleSlider.setShowTickMarks(true);
        windAngleSlider.setMajorTickUnit(90);
        windAngleSlider.setMinorTickCount(2);
        windStrengthSlider = new Slider(0, 200, 0);
        windStrengthSlider.setShowTickLabels(true);
        windStrengthSlider.setShowTickMarks(true);
        windStrengthSlider.setMajorTickUnit(50);
        windStrengthSlider.setMinorTickCount(4);

        materialChoice = new ChoiceBox<>();
        materialChoice.getItems().addAll(Material.values());
        materialChoice.setValue(Material.RUBBER);

        Label title = new Label("External Effects");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: 700;");

        Label gravityLabel = new Label("Gravity");
        Label windLabel = new Label("Wind");
        Label materialLabel = new Label("Material");
        gravityLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #5a4a3a;");
        windLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #5a4a3a;");
        materialLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #5a4a3a;");

        Label angleLabel = new Label("Angle");
        Label strengthLabel = new Label("Strength");
        angleLabel.setMinWidth(70);
        strengthLabel.setMinWidth(70);

        GridPane windGrid = new GridPane();
        windGrid.setHgap(8);
        windGrid.setVgap(6);
        ColumnConstraints labelCol = new ColumnConstraints();
        labelCol.setMinWidth(70);
        ColumnConstraints sliderCol = new ColumnConstraints();
        sliderCol.setHgrow(javafx.scene.layout.Priority.ALWAYS);
        windGrid.getColumnConstraints().addAll(labelCol, sliderCol);
        windGrid.add(angleLabel, 0, 0);
        windGrid.add(windAngleSlider, 1, 0);
        windGrid.add(strengthLabel, 0, 1);
        windGrid.add(windStrengthSlider, 1, 1);
        GridPane.setFillWidth(windAngleSlider, true);
        GridPane.setFillWidth(windStrengthSlider, true);

        HBox gravityRow = new HBox(8, new Label("Value"), gravitySlider);
        gravityRow.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(gravitySlider, javafx.scene.layout.Priority.ALWAYS);

        VBox gravityBox = new VBox(6, gravityLabel, gravityRow);
        VBox windBox = new VBox(6, windLabel, windGrid);
        VBox materialBox = new VBox(6, materialLabel, materialChoice);

        VBox controls = new VBox(12,
                title,
                new Separator(),
                gravityBox,
                new Separator(),
                windBox,
                new Separator(),
                materialBox
        );
        controls.setPrefWidth(width);
        controls.setPadding(new Insets(16));
        controls.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #f6f2ea, #efe2d0);" +
                "-fx-border-color: #cbb89a;" +
                "-fx-border-width: 1 0 0 1;"
        );

        listenersInitialized = false;
        setupListeners();
        return controls;
    }

    private void setupListeners() {
        if (listenersInitialized || controlledWorld == null) {
            return;
        }
        listenersInitialized = true;

        gravitySlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            double gravity = newVal.doubleValue();
            controlledWorld.getGravity().setGravity(gravity);
            controlledWorld.setGravityEnabled(gravity > 0);
        });

        windAngleSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateWind());
        windStrengthSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateWind());
    }

    private void updateWind() {
        double angleRad = Math.toRadians(windAngleSlider.getValue());
        double speed = windStrengthSlider.getValue();
        Vector2D windVelocity = new Vector2D(Math.cos(angleRad), Math.sin(angleRad)).multiply(speed);
        controlledWorld.getWind().setWindVelocity(windVelocity);
        controlledWorld.setWindEnabled(speed > 0);
    }
}
