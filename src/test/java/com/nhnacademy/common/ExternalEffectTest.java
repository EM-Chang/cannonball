package com.nhnacademy.common;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Boundable;
import com.nhnacademy.common.externalEffect.Gravity;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.RectangleBounds;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.Balls.PhysicsBall;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExternalEffectTest {

    @Test
    void testGravity() {
        PhysicsBall ball = new PhysicsBall(100, 100, 20, 0.8);
        Gravity gravity = new Gravity(10, new Vector2D(0, 1));

        double initialY = ball.getY();

        for (int i = 0; i < 100; i++) {
            gravity.apply(ball, 0.01);
            ball.update(0.01);
        }

        double expectedDistance = 0.5 * 10 * 1 * 1;
        assertEquals(initialY + expectedDistance, ball.getY(), 1.0);
    }

    @Test
    void testRestitution() {
        PhysicsBall ball = new PhysicsBall(100, 190, 20, 0.8);
        ball.setVelocity(new Vector2D(0, 100));

        Floor floor = new Floor(0, 200, 800, 50);
        ball.handleCollision(floor);

        assertEquals(-80, ball.getVelocity().getY(), 0.1);
    }

    @Test
    void testEnergyConservation() {
        PhysicsBall ball = new PhysicsBall(100, 190, 20, 1.0);
        ball.setVelocity(new Vector2D(0, 100));

        double initialSpeed = ball.getVelocity().magnitude();
        Floor floor = new Floor(0, 200, 800, 50);
        ball.handleCollision(floor);

        double finalSpeed = ball.getVelocity().magnitude();
        assertEquals(initialSpeed, finalSpeed, initialSpeed * 0.01);
    }

    private static class Floor implements com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable {
        private final Bounds bounds;

        private Floor(double x, double y, double width, double height) {
            this.bounds = new RectangleBounds(x, y, width, height);
        }

        @Override
        public Bounds getBounds() {
            return bounds;
        }

        @Override
        public void handleCollision(com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable other) {
            // no-op for test
        }

        @Override
        public com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction getCollisionAction() {
            return com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction.BOUNCE;
        }

        @Override
        public void setCollisionAction(com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction action) {
            // no-op for test
        }
    }
}
