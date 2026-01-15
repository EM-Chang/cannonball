package com.nhnacademy.common.externalEffect;

import com.nhnacademy.common.geometry.Vector2D;
import java.util.ArrayList;
import java.util.List;

/*
Entities in this engine move consistently under the same global forces.

*/

public class PhysicsEngine {
    private static final double DEFAULT_AIR_DENSITY = 1.2;

    private final List<Vector2D> globalForces = new ArrayList<>();
    private final List<PhysicsObject> objects = new ArrayList<>();
    private double airDensity = DEFAULT_AIR_DENSITY;

    public void addGlobalForce(Vector2D force) {
        if (force == null) {
            throw new IllegalArgumentException("force must not be null");
        }
        globalForces.add(force);
    }

    public void addObject(PhysicsObject object) {
        if (object == null) {
            throw new IllegalArgumentException("object must not be null");
        }
        objects.add(object);
    }

    public void update(double deltaTime) {
        for (PhysicsObject object : objects) {
            for (Vector2D force : globalForces) {
                object.applyForce(force);
            }
        }

        for (PhysicsObject object : objects) {
            object.update(deltaTime);
        }

        // Collision handling can be plugged in here.
    }

    public double getAirDensity() {
        return airDensity;
    }

    public void setAirDensity(double airDensity) {
        if (airDensity < 0) {
            throw new IllegalArgumentException("airDensity must be >= 0");
        }
        this.airDensity = airDensity;
    }
}
