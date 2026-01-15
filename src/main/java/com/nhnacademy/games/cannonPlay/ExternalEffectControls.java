package com.nhnacademy.games.cannonPlay;

import com.nhnacademy.common.externalEffect.PhysicsWorld;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.physics.Material;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.Slider;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ExternalEffectControls {
    private Slider gravitySlider;
    private Slider windAngleSlider;
    private Slider windStrengthSlider;
    private Slider staticFrictionSlider;
    private Slider kineticFrictionSlider;
    private Slider airResistanceSlider;
    private CheckBox frictionToggle;
    private CheckBox airResistanceToggle;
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

        airResistanceSlider = new Slider(0, 5.0, 0.47);
        airResistanceSlider.setShowTickLabels(true);
        airResistanceSlider.setShowTickMarks(true);
        airResistanceSlider.setMajorTickUnit(1.0);
        airResistanceSlider.setMinorTickCount(4);

        staticFrictionSlider = new Slider(0, 1.5, 0.5);
        staticFrictionSlider.setShowTickLabels(true);
        staticFrictionSlider.setShowTickMarks(true);
        staticFrictionSlider.setMajorTickUnit(0.5);
        staticFrictionSlider.setMinorTickCount(4);

        kineticFrictionSlider = new Slider(0, 1.0, 0.3);
        kineticFrictionSlider.setShowTickLabels(true);
        kineticFrictionSlider.setShowTickMarks(true);
        kineticFrictionSlider.setMajorTickUnit(0.2);
        kineticFrictionSlider.setMinorTickCount(4);

        frictionToggle = new CheckBox("Enable Surface Friction");
        frictionToggle.setSelected(true);
        airResistanceToggle = new CheckBox("Enable Air Resistance");
        airResistanceToggle.setSelected(true);

        materialChoice = new ChoiceBox<>();
        materialChoice.getItems().addAll(Material.values());
        materialChoice.setValue(Material.RUBBER);

        Label gravityLabel = new Label("Gravity [pixels/s^2]");
        Label windLabel = new Label("Wind");
        Label frictionLabel = new Label("Surface Friction [unitless]");
        Label airResistanceLabel = new Label("Air Resistance [unitless]");
        Label materialLabel = new Label("Material");
        gravityLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #5a4a3a;");
        windLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #5a4a3a;");
        frictionLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #5a4a3a;");
        airResistanceLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #5a4a3a;");
        materialLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #5a4a3a;");

        Label angleLabel = new Label("Angle (0° is along the horizontal from the top-left origin; angles increase clockwise)");
        Label strengthLabel = new Label("Strength [pixels/s]");
        angleLabel.setMinWidth(110);
        strengthLabel.setMinWidth(110);
        angleLabel.setWrapText(true);
        strengthLabel.setWrapText(true);
        angleLabel.setMaxWidth(160);
        strengthLabel.setMaxWidth(160);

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
        VBox airResistanceBox = new VBox(6,
                airResistanceLabel,
                airResistanceToggle,
                airResistanceSlider
        );
        VBox frictionBox = new VBox(6,
                frictionLabel,
                frictionToggle,
                new Label("Static [unitless]"),
                staticFrictionSlider,
                new Label("Kinetic [unitless]"),
                kineticFrictionSlider
        );
        VBox materialBox = new VBox(6, materialLabel, materialChoice);

        VBox controls = new VBox(12,
                airResistanceBox,
                new Separator(),
                gravityBox,
                new Separator(),
                windBox,
                new Separator(),
                frictionBox,
                new Separator(),
                materialBox
        );
        controls.setPrefWidth(width);
        controls.setPadding(new Insets(16));
        controls.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #f6f2ea, #efe2d0);" +
                "-fx-border-color: #cbb89a;" +
                "-fx-border-width: 1 0 0 1;" +
                "-fx-background-radius: 6;"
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

        airResistanceToggle.selectedProperty().addListener((obs, oldVal, newVal) ->
                controlledWorld.setAirResistanceEnabled(Boolean.TRUE.equals(newVal)));
        airResistanceSlider.valueProperty().addListener((obs, oldVal, newVal) ->
                controlledWorld.getAirResistance().setDragCoefficient(newVal.doubleValue()));

        frictionToggle.selectedProperty().addListener((obs, oldVal, newVal) ->
                controlledWorld.setSurfaceFrictionEnabled(Boolean.TRUE.equals(newVal)));
        staticFrictionSlider.valueProperty().addListener((obs, oldVal, newVal) ->
                controlledWorld.getSurfaceFriction().setStaticCoefficient(newVal.doubleValue()));
        kineticFrictionSlider.valueProperty().addListener((obs, oldVal, newVal) ->
                controlledWorld.getSurfaceFriction().setKineticCoefficient(newVal.doubleValue()));

        materialChoice.valueProperty().addListener((obs, oldVal, newVal) -> applyMaterialDefaults(newVal));
        applyMaterialDefaults(materialChoice.getValue());
    }

    private void updateWind() {
        double angleRad = Math.toRadians(windAngleSlider.getValue());
        double speed = windStrengthSlider.getValue();
        Vector2D windVelocity = new Vector2D(Math.cos(angleRad), Math.sin(angleRad)).multiply(speed);
        controlledWorld.getWind().setWindVelocity(windVelocity);
        controlledWorld.setWindEnabled(speed > 0);
    }

    private void applyMaterialDefaults(Material material) {
        if (material == null) {
            return;
        }
        double staticCoeff;
        double kineticCoeff;
        switch (material) {
            case RUBBER -> {
                staticCoeff = 1.0;
                kineticCoeff = 0.7;
            }
            case STEEL -> {
                staticCoeff = 0.6;
                kineticCoeff = 0.4;
            }
            case WOOD -> {
                staticCoeff = 0.5;
                kineticCoeff = 0.3;
            }
            case GLASS -> {
                staticCoeff = 0.4;
                kineticCoeff = 0.25;
            }
            case CLAY -> {
                staticCoeff = 0.2;
                kineticCoeff = 0.1;
            }
            case SUPER_BALL -> {
                staticCoeff = 0.9;
                kineticCoeff = 0.6;
            }
            default -> {
                staticCoeff = 0.5;
                kineticCoeff = 0.3;
            }
        }
        staticFrictionSlider.setValue(staticCoeff);
        kineticFrictionSlider.setValue(kineticCoeff);
    }
}
