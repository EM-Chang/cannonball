package com.nhnacademy.common.externalEffect;

import com.nhnacademy.common.geometry.Vector2D;
import java.util.ArrayList;
import java.util.List;

public class PhysicsWorld {
    private static final double DEFAULT_GRAVITY = 500.0;
    private static final double DEFAULT_DRAG_COEFFICIENT = 0.47;
    private static final double DEFAULT_STATIC_FRICTION = 0.5;
    private static final double DEFAULT_KINETIC_FRICTION = 0.3;
    private static final double DEFAULT_FRICTION_THRESHOLD = 0.01;

    private final PhysicsEngine physicsEngine = new PhysicsEngine();
    private final List<PhysicsObject> objects = new ArrayList<>();

    private final Gravity gravity = new Gravity(DEFAULT_GRAVITY, new Vector2D(0, 1));
    private final Wind wind = new Wind(Vector2D.zero(), 0);
    private final SurfaceFriction surfaceFriction =
            new SurfaceFriction(DEFAULT_STATIC_FRICTION, DEFAULT_KINETIC_FRICTION, DEFAULT_FRICTION_THRESHOLD);
    private final AirResistance airResistance = new AirResistance(DEFAULT_DRAG_COEFFICIENT);

    private boolean gravityEnabled = true;
    private boolean windEnabled = false;
    private boolean surfaceFrictionEnabled = true;
    private boolean airResistanceEnabled = true;

    public void addObject(PhysicsObject object) {
        if (object == null) {
            throw new IllegalArgumentException("object must not be null");
        }
        objects.add(object);
        physicsEngine.addObject(object);
    }

    public void update(double deltaTime) {
        for (PhysicsObject object : objects) {
            if (gravityEnabled) {
                gravity.apply(object, deltaTime);
            }
            if (windEnabled) {
                wind.apply(object, deltaTime);
            }
            if (surfaceFrictionEnabled) {
                surfaceFriction.apply(object, deltaTime);
            }
            if (airResistanceEnabled) {
                airResistance.apply(object, deltaTime);
            }
        }
        physicsEngine.update(deltaTime);
    }

    public PhysicsEngine getPhysicsEngine() {
        return physicsEngine;
    }

    public Gravity getGravity() {
        return gravity;
    }

    public Wind getWind() {
        return wind;
    }

    public SurfaceFriction getSurfaceFriction() {
        return surfaceFriction;
    }

    public AirResistance getAirResistance() {
        return airResistance;
    }

    public boolean isGravityEnabled() {
        return gravityEnabled;
    }

    public void setGravityEnabled(boolean gravityEnabled) {
        this.gravityEnabled = gravityEnabled;
    }

    public boolean isWindEnabled() {
        return windEnabled;
    }

    public void setWindEnabled(boolean windEnabled) {
        this.windEnabled = windEnabled;
    }

    public boolean isSurfaceFrictionEnabled() {
        return surfaceFrictionEnabled;
    }

    public void setSurfaceFrictionEnabled(boolean surfaceFrictionEnabled) {
        this.surfaceFrictionEnabled = surfaceFrictionEnabled;
    }

    public boolean isAirResistanceEnabled() {
        return airResistanceEnabled;
    }

    public void setAirResistanceEnabled(boolean airResistanceEnabled) {
        this.airResistanceEnabled = airResistanceEnabled;
    }
}
