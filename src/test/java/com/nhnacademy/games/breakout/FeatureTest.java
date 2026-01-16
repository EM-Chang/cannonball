package com.nhnacademy.games.breakout;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Breakable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.RectangleBounds;
import com.nhnacademy.common.studyLab.FireBall;
import com.nhnacademy.games.breakout.studyLab.ComboSystem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FeatureTest {

    @Test
    void testComboMultiplier() {
        ComboSystem combo = new ComboSystem();

        assertEquals(1, combo.getMultiplier());

        for (int i = 0; i < 5; i++) {
            combo.addHit();
        }
        assertEquals(2, combo.getMultiplier());

        for (int i = 0; i < 5; i++) {
            combo.addHit();
        }
        assertEquals(4, combo.getMultiplier());
    }

    @Test
    void testFireBallPiercing() {
        FireBall fireBall = new FireBall(100, 100, 10);
        TestBreakableCollidable brick1 = new TestBreakableCollidable(100, 80, 70, 20, 1);
        TestBreakableCollidable brick2 = new TestBreakableCollidable(100, 60, 70, 20, 1);

        fireBall.handleCollision(brick1);
        fireBall.handleCollision(brick2);

        assertTrue(brick1.isBroken());
        assertTrue(brick2.isBroken());
    }

    private static class TestBreakableCollidable implements Breakable, Collidable {
        private final Bounds bounds;
        private int hitPoints;

        private TestBreakableCollidable(double x, double y, double width, double height, int hitPoints) {
            this.bounds = new RectangleBounds(x, y, width, height);
            this.hitPoints = hitPoints;
        }

        @Override
        public void hit(int damage) {
            hitPoints -= damage;
        }

        @Override
        public boolean isBroken() {
            return hitPoints <= 0;
        }

        @Override
        public int getPoints() {
            return 0;
        }

        @Override
        public Bounds getBounds() {
            return bounds;
        }

        @Override
        public void handleCollision(Collidable other) {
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
