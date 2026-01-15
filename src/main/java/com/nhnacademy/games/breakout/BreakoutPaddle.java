package com.nhnacademy.games.breakout;

import com.nhnacademy.common.behaviorcontracts.CollisionAction;
import com.nhnacademy.common.behaviorcontracts.Movable;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.Ball;
import com.nhnacademy.common.world.Box;
import javafx.scene.paint.Color;

public class BreakoutPaddle extends Box implements Movable {
    private double targetX;
    private double speed;
    private Vector2D velocity = Vector2D.zero();
    private double boundaryMinX = 0;
    private double boundaryMaxX = Double.MAX_VALUE;

    public BreakoutPaddle(Point position,
                          double width,
                          double height,
                          Color color,
                          double speed) {
        super(position, width, height, color, CollisionAction.BOUNCE);
        this.targetX = position.getX() + (width / 2.0);
        this.speed = speed;
    }

    public BreakoutPaddle(Point position,
                          double width,
                          double height,
                          Color color,
                          CollisionAction collisionAction,
                          double speed) {
        super(position, width, height, color, collisionAction);
        this.targetX = position.getX() + (width / 2.0);
        this.speed = speed;
    }

    public void setTargetX(double targetX) {
        this.targetX = targetX;
    }

    @Override
    public void move(double deltaTime) {
        double centerX = getPosition().getX() + (getWidth() / 2.0);
        double diff = targetX - centerX;
        double dx = diff * speed;
        velocity = new Vector2D(deltaTime == 0 ? 0 : dx / deltaTime, 0);

        setPosition(new Point(getPosition().getX() + dx, getPosition().getY()));
        clampPosition();
    }

    public double calculateReflectionAngle(Ball ball) {
        if (ball == null) {
            throw new IllegalArgumentException("ball must not be null");
        }
        double hitPosition = (ball.getCenter().getX() - getPosition().getX()) / getWidth();
        return (hitPosition - 0.5) * Math.PI / 3.0;
    }

    public void clampPosition() {
        double minX = boundaryMinX;
        double maxX = boundaryMaxX - getWidth();
        double clampedX = Math.max(minX, Math.min(getPosition().getX(), maxX));
        if (clampedX != getPosition().getX()) {
            setPosition(new Point(clampedX, getPosition().getY()));
        }
    }

    public void setBounds(double minX, double maxX) {
        if (maxX <= minX) {
            throw new IllegalArgumentException("maxX must be greater than minX");
        }
        this.boundaryMinX = minX;
        this.boundaryMaxX = maxX;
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
