package com.nhnacademy.games.breakout;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Boundable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Breakable;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.Balls.Ball;
import com.nhnacademy.common.world.staticForWorld.ExplodingBrick;
import com.nhnacademy.common.world.staticForWorld.MultiHitBrick;
import com.nhnacademy.common.world.Balls.PowerUp;
import com.nhnacademy.common.world.staticForWorld.PowerUpBrick;
import com.nhnacademy.common.world.staticForWorld.SimpleBrick;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BreakoutWorldTest {

    @Test
    void testWallCreation() {
        BreakoutWorld world = new BreakoutWorld(800, 600);

        assertEquals(3, world.getWalls().size());
    }

    @Test
    void testBrickCreation() {
        BreakoutWorld world = new BreakoutWorld(800, 600);

        world.createLevel(1);

        List<Breakable> bricks = world.getBricks();
        assertEquals(24, bricks.size());
        assertTrue(bricks.stream().anyMatch(brick -> brick instanceof ExplodingBrick));
        assertTrue(bricks.stream().anyMatch(brick -> brick instanceof PowerUpBrick));
        assertTrue(bricks.stream().anyMatch(brick -> brick instanceof MultiHitBrick));
        assertTrue(bricks.stream().anyMatch(brick -> brick instanceof SimpleBrick));
    }

    @Test
    void testBallWallCollision() {
        BreakoutWorld world = new BreakoutWorld(800, 600);
        Ball ball = new Ball(5, 300, 10);
        ball.setVelocity(new Vector2D(-100, 0));
        world.addBall(ball);

        world.update(0.01);

        assertTrue(ball.getVelocity().getX() > 0);
    }

    @Test
    void testBallBrickCollision() {
        BreakoutWorld world = new BreakoutWorld(800, 600);
        world.createLevel(1);

        int initialBrickCount = world.getBricks().size();
        int initialScore = world.getScore();

        Ball ball = world.getBalls().get(0);
        Breakable brick = world.getBricks().get(0);
        Bounds bounds = ((Boundable) brick).getBounds();
        double centerX = bounds.getMinX() + (bounds.getWidth() / 2.0);
        double startY = bounds.getMaxY() + ball.getRadius() + 1;
        ball.setPosition(centerX, startY);
        ball.setVelocity(new Vector2D(0, -200));

        for (int i = 0; i < 20; i++) {
            world.update(0.016);
        }

        assertTrue(world.getBricks().size() < initialBrickCount);
        assertTrue(world.getScore() > initialScore);
    }

    @Test
    void testExplosionChainReaction() {
        BreakoutWorld world = new BreakoutWorld(800, 600);
        ExplodingBrick exploding = new ExplodingBrick(100, 100, 40, 20,
                javafx.scene.paint.Color.ORANGE, 50, 80, 2);
        SimpleBrick neighbor = new SimpleBrick(130, 110, 40, 20,
                javafx.scene.paint.Color.BLUE, 10);
        world.addBrick(exploding);
        world.addBrick(neighbor);

        Ball ball = new Ball(120, 110, 10);
        ball.setVelocity(new Vector2D(0, -100));
        world.addBall(ball);

        world.update(0);

        assertTrue(exploding.isBroken());
        assertTrue(neighbor.isBroken());
        assertTrue(world.getScore() >= 60);
    }

    @Test
    void testPowerUpDropOnDestruction() {
        BreakoutWorld world = new BreakoutWorld(800, 600);
        PowerUpBrick brick = new PowerUpBrick(200, 100, 40, 20,
                javafx.scene.paint.Color.GREEN, 20,
                com.nhnacademy.common.behaviorcontracts.worldcontracts.PowerUpProvider.PowerUpType.WIDER_PADDLE, 1.0);
        world.addBrick(brick);

        Ball ball = new Ball(220, 110, 10);
        ball.setVelocity(new Vector2D(0, -100));
        world.addBall(ball);

        world.update(0);

        List<PowerUp> powerUps = world.getPowerUps();
        assertEquals(1, powerUps.size());
        assertNotNull(powerUps.get(0).getType());
    }
}
