package com.nhnacademy.games.cannonPlay;

import com.nhnacademy.common.externalEffect.Gravity;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.Cannon;
import com.nhnacademy.common.world.CannonGameWorld;
import com.nhnacademy.common.world.entityForWorld.Projectile;
import com.nhnacademy.common.world.ProjectileType;
import com.nhnacademy.common.world.staticForWorld.Target;
import com.nhnacademy.common.world.TargetType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CannonGameTest {

    @Test
    void testProjectileTrajectory() {
        Projectile projectile = new Projectile(0, 0, new Vector2D(100, -100), ProjectileType.NORMAL);

        assertEquals(100, projectile.getVelocity().getX(), 0.001);
        assertEquals(-100, projectile.getVelocity().getY(), 0.001);

        Gravity gravity = new Gravity(500, new Vector2D(0, 1));
        gravity.apply(projectile, 0.1);
        projectile.update(0.1);

        assertTrue(projectile.getVelocity().getY() > -100);
    }

    @Test
    void testCannonAngleLimits() {
        Cannon cannon = new Cannon(100, 500);

        cannon.adjustAngle(-Math.PI);
        assertTrue(cannon.getAngle() >= -Math.PI / 2.0);

        cannon.adjustAngle(Math.PI);
        assertTrue(cannon.getAngle() <= 0.0);
    }

    @Test
    void testTargetDamage() {
        Target target = new Target(100, 100, 50, 50, TargetType.WOODEN);

        assertFalse(target.isDestroyed());

        target.takeDamage(1.0);

        assertTrue(target.isDestroyed());
        assertEquals(50, target.getPoints());
    }

    @Test
    void testExplosionDamage() {
        CannonGameWorld world = new CannonGameWorld(800, 600);
        Target target = new Target(200, 200, 50, 50, TargetType.STONE);
        world.addTarget(target);

        Projectile explosive = new Projectile(225, 225, new Vector2D(0, 0), ProjectileType.EXPLOSIVE);
        explosive.explode();

        world.handleExplosion(explosive);

        assertTrue(target.isDestroyed());
        assertEquals(0.0, target.getHealth(), 0.001);
    }
}
