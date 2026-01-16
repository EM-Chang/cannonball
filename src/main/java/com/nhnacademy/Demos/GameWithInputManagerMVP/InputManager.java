package com.nhnacademy.Demos.GameWithInputManagerMVP;

import com.nhnacademy.common.geometry.Point;
import java.util.HashSet;
import java.util.Set;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;

public class InputManager {
    private final Set<KeyCode> pressedKeys = new HashSet<>();
    private final Set<KeyCode> justPressedKeys = new HashSet<>();
    private final Set<KeyCode> justReleasedKeys = new HashSet<>();

    private double mouseX;
    private double mouseY;
    private boolean mousePressed = false;
    private boolean mouseJustPressed = false;
    private boolean mouseJustReleased = false;
    private MouseButton mouseButton;

    public void attachToScene(Scene scene) {
        if (scene == null) {
            throw new IllegalArgumentException("scene must not be null");
        }
        scene.setOnKeyPressed(event -> {
            if (!pressedKeys.contains(event.getCode())) {
                justPressedKeys.add(event.getCode());
            }
            pressedKeys.add(event.getCode());
        });

        scene.setOnKeyReleased(event -> {
            pressedKeys.remove(event.getCode());
            justReleasedKeys.add(event.getCode());
        });

        scene.setOnMousePressed(event -> {
            mousePressed = true;
            mouseJustPressed = true;
            mouseButton = event.getButton();
            mouseX = event.getX();
            mouseY = event.getY();
        });

        scene.setOnMouseReleased(event -> {
            mousePressed = false;
            mouseJustReleased = true;
        });

        scene.setOnMouseMoved(event -> {
            mouseX = event.getX();
            mouseY = event.getY();
        });

        scene.setOnMouseDragged(event -> {
            mouseX = event.getX();
            mouseY = event.getY();
        });
    }

    public void update() {
        justPressedKeys.clear();
        justReleasedKeys.clear();
        mouseJustPressed = false;
        mouseJustReleased = false;
    }

    public boolean isKeyPressed(KeyCode code) {
        return pressedKeys.contains(code);
    }

    public boolean isKeyJustPressed(KeyCode code) {
        return justPressedKeys.contains(code);
    }

    public boolean isKeyJustReleased(KeyCode code) {
        return justReleasedKeys.contains(code);
    }

    public Set<KeyCode> getJustPressedKeys() {
        return Set.copyOf(justPressedKeys);
    }

    public double getMouseX() {
        return mouseX;
    }

    public double getMouseY() {
        return mouseY;
    }

    public Point getMousePosition() {
        return new Point(mouseX, mouseY);
    }

    public boolean isMousePressed() {
        return mousePressed;
    }

    public boolean isMouseJustPressed() {
        return mouseJustPressed;
    }

    public boolean isMouseJustReleased() {
        return mouseJustReleased;
    }

    public MouseButton getMouseButton() {
        return mouseButton;
    }
}
