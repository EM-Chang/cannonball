package com.nhnacademy.common.world.Balls;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import javafx.scene.paint.Color;

public class MovableBox extends Box implements Movable {
    private Vector2D velocity;

    public MovableBox(Point position,
                      double width,
                      double height,
                      Color color,
                      CollisionAction collisionAction,
                      Vector2D velocity) {
        super(position, width, height, color, collisionAction);
        setVelocity(velocity);
    }

    @Override
    public void move(double deltaTime) {
        Point position = getPosition();
        double newX = position.getX() + (velocity.getX() * deltaTime);
        double newY = position.getY() + (velocity.getY() * deltaTime);
        setPosition(new Point(newX, newY));
    }

    @Override
    public Vector2D getVelocity() {
        return velocity;
    }

    @Override
    public void setVelocity(Vector2D velocity) {
        if (velocity == null) {
            throw new IllegalArgumentException("velocity must not be null");
        }
        this.velocity = velocity;
    }
}
