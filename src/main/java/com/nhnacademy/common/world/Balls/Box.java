package com.nhnacademy.common.world.Balls;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Paintable;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.RectangleBounds;
import com.nhnacademy.common.geometry.Vector2D;
import javafx.scene.paint.Color;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;

public class Box implements Paintable, Collidable {
    private Point position;
    private double width;
    private double height;
    private Color color;
    private CollisionAction collisionAction;

    public Box(Point position, double width, double height, Color color, CollisionAction collisionAction) {
        if (position == null) {
            throw new IllegalArgumentException("position must not be null");
        }
        if (width <= 0) {
            throw new IllegalArgumentException("width must be > 0");
        }
        if (height <= 0) {
            throw new IllegalArgumentException("height must be > 0");
        }
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
        if (collisionAction == null) {
            throw new IllegalArgumentException("collisionAction must not be null");
        }
        this.position = position;
        this.width = width;
        this.height = height;
        this.color = color;
        this.collisionAction = collisionAction;
    }

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        if (position == null) {
            throw new IllegalArgumentException("position must not be null");
        }
        this.position = position;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
        this.color = color;
    }

    @Override
    public void setCollisionAction(CollisionAction collisionAction) {
        if (collisionAction == null) {
            throw new IllegalArgumentException("collisionAction must not be null");
        }
        this.collisionAction = collisionAction;
    }

    @Override
    public void paint(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        gc.setFill(color);
        gc.fillRect(position.getX(), position.getY(), width, height);
    }

    @Override
    public Bounds getBounds() {
        return new RectangleBounds(position.getX(), position.getY(), width, height);
    }

    @Override
    public void handleCollision(Collidable other) {
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
        switch (collisionAction) {
            case BOUNCE -> {
                if (other instanceof com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable) {
                    com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable movable =
                            (com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable) other;
                    Vector2D velocity = movable.getVelocity();
                    movable.setVelocity(velocity.multiply(-1));
                }
            }
            case STOP -> {
                if (other instanceof com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable) {
                    com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable movable =
                            (com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable) other;
                    movable.setVelocity(Vector2D.zero());
                }
            }
            case DESTROY, PASS, CUSTOM -> {
                // Handled by game-specific logic.
            }
            default -> {
                // no-op
            }
        }
    }

    @Override
    public CollisionAction getCollisionAction() {
        return collisionAction;
    }
}
