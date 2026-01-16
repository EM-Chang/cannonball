package com.nhnacademy.common.world.Balls;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.externalEffect.PhysicsObject;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;

public class PhysicsBall extends Ball implements PhysicsObject {
    private static final double DENSITY = 1.0;
    private static final double REST_THRESHOLD = 0.0001;

    private Vector2D velocity = Vector2D.zero();
    private Vector2D acceleration = Vector2D.zero();
    private double mass;
    private double restitution;

    public PhysicsBall(Point center, double radius, double restitution) {
        super(center, radius);
        setRestitution(restitution);
        updateMass();
        setVelocity(Vector2D.zero());
    }

    public PhysicsBall(double x, double y, double radius, double restitution) {
        this(new Point(x, y), radius, restitution);
    }

    private void updateMass() {
        double area = Math.PI * getRadius() * getRadius();
        this.mass = DENSITY * area;
    }

    @Override
    public Point getPosition() {
        return getCenter();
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
        super.setVelocity(velocity);
    }

    @Override
    public double getMass() {
        return mass;
    }

    @Override
    public void applyForce(Vector2D force) {
        if (force == null) {
            throw new IllegalArgumentException("force must not be null");
        }
        Vector2D delta = force.multiply(1.0 / mass);
        acceleration = acceleration.add(delta);
    }

    @Override
    public void update(double deltaTime) {
        velocity = velocity.add(acceleration.multiply(deltaTime));
        Point center = getCenter();
        Vector2D displacement = velocity.multiply(deltaTime);
        moveTo(center.add(displacement));
        acceleration = Vector2D.zero();
        super.setVelocity(velocity);
    }

    public void setRestitution(double restitution) {
        if (restitution < 0 || restitution > 1) {
            throw new IllegalArgumentException("restitution must be between 0 and 1");
        }
        this.restitution = restitution;
    }

    public double getRestitution() {
        return restitution;
    }

    @Override
    public void handleCollision(Collidable other) {
        if (other instanceof com.nhnacademy.common.behaviorcontracts.worldcontracts.Boundable) {
            Bounds bounds = ((com.nhnacademy.common.behaviorcontracts.worldcontracts.Boundable) other).getBounds();
            double bottom = getCenter().getY() + getRadius();
            if (velocity.getY() > 0 && bottom > bounds.getMinY()) {
                double newY = bounds.getMinY() - getRadius();
                moveTo(new Point(getCenter().getX(), newY));
                double newVy = -velocity.getY() * restitution;
                if (Math.abs(newVy) < REST_THRESHOLD) {
                    newVy = 0;
                }
                setVelocity(new Vector2D(velocity.getX(), newVy));
                return;
            }
        }
        super.handleCollision(other);
    }
}
