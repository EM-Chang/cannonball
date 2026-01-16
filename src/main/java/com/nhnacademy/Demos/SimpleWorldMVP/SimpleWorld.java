package com.nhnacademy.Demos.SimpleWorldMVP;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Paintable;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.render.GraphicsContextAdapter;
import com.nhnacademy.common.world.Balls.Box;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class SimpleWorld {
    private final double width;
    private final double height;
    private final List<Object> gameObjects = new ArrayList<>();
    private final List<Box> boundaries = new ArrayList<>();

    public SimpleWorld(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("width and height must be > 0");
        }
        this.width = width;
        this.height = height;
        createBoundaries();
    }

    public void addObject(Object object) {
        if (object == null) {
            throw new IllegalArgumentException("object must not be null");
        }
        gameObjects.add(object);
    }

    public void removeObject(Object object) {
        if (object == null) {
            throw new IllegalArgumentException("object must not be null");
        }
        if (!gameObjects.remove(object)) {
            throw new IllegalArgumentException("object not found in world");
        }
    }

    public List<Object> getGameObjects() {
        return new ArrayList<>(gameObjects);
    }

    public List<Box> getBoundaries() {
        return new ArrayList<>(boundaries);
    }

    private void createBoundaries() {
        double thickness = 20;
        boundaries.clear();
        boundaries.add(new Box(new Point(-thickness, -thickness),
                width + (2 * thickness), thickness,
                Color.GRAY, CollisionAction.BOUNCE));
        boundaries.add(new Box(new Point(-thickness, height),
                width + (2 * thickness), thickness,
                Color.GRAY, CollisionAction.BOUNCE));
        boundaries.add(new Box(new Point(-thickness, 0),
                thickness, height,
                Color.GRAY, CollisionAction.BOUNCE));
        boundaries.add(new Box(new Point(width, 0),
                thickness, height,
                Color.GRAY, CollisionAction.BOUNCE));
    }

    public void update(double deltaTime) {
        for (Object obj : gameObjects) {
            if (obj instanceof Movable) {
                ((Movable) obj).move(deltaTime);
            }
        }

        for (int i = 0; i < gameObjects.size(); i++) {
            Object objA = gameObjects.get(i);
            if (!(objA instanceof Collidable)) {
                continue;
            }
            Collidable collidableA = (Collidable) objA;
            for (int j = i + 1; j < gameObjects.size(); j++) {
                Object objB = gameObjects.get(j);
                if (!(objB instanceof Collidable)) {
                    continue;
                }
                Collidable collidableB = (Collidable) objB;
                if (collidableA.isColliding(collidableB)) {
                    collidableA.handleCollision(collidableB);
                    collidableB.handleCollision(collidableA);
                }
            }
        }

        for (Object obj : gameObjects) {
            if (!(obj instanceof Collidable)) {
                continue;
            }
            Collidable collidable = (Collidable) obj;
            for (Box boundary : boundaries) {
                if (collidable.isColliding(boundary)) {
                    collidable.handleCollision(boundary);
                }
            }
        }
    }

    public void render(GraphicsContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        render(new GraphicsContextAdapter(gc));
    }

    public void render(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, width, height);
        for (Object obj : gameObjects) {
            if (obj instanceof Paintable) {
                ((Paintable) obj).paint(gc);
            }
        }
    }
}
