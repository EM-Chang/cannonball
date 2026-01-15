package com.nhnacademy.common.world.staticForWorld;

import com.nhnacademy.common.behaviorcontracts.Collidable;
import com.nhnacademy.common.behaviorcontracts.CollisionAction;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.render.DrawingContext;
import javafx.scene.paint.Color;

public class UnbreakableBrick extends StaticObject implements Collidable {
    private CollisionAction collisionAction = CollisionAction.BOUNCE;

    public UnbreakableBrick(double x, double y, double width, double height, Color color) {
        this(new Point(x, y), width, height, color);
    }

    public UnbreakableBrick(Point position, double width, double height, Color color) {
        super(position, width, height, color);
    }

    @Override
    public void handleCollision(Collidable other) {
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
        // No state change for unbreakable walls.
    }

    @Override
    public CollisionAction getCollisionAction() {
        return collisionAction;
    }

    @Override
    public void setCollisionAction(CollisionAction action) {
        if (action == null) {
            throw new IllegalArgumentException("collisionAction must not be null");
        }
        this.collisionAction = action;
    }

    @Override
    public void paint(DrawingContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        gc.setFill(color);
        gc.fillRect(x, y, width, height);
    }
}
