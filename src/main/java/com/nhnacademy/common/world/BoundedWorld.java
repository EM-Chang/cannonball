package com.nhnacademy.common.world;

import com.nhnacademy.common.physics.BallCollision;
import com.nhnacademy.common.physics.CollisionDetector;
import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.BoundedBall;
import com.nhnacademy.common.world.entityForWorld.MovableBall;
import java.util.List;

public class BoundedWorld extends MovableWorld {
    public BoundedWorld(int width, int height) {
        super(width, height);
    }

    @Override
    public void add(Ball ball) {
        super.add(ball);
        if (ball instanceof BoundedBall) {
            ((BoundedBall) ball).setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override
    public void update(double deltaTime) {
        super.update(deltaTime);

        List<Ball> balls = getBalls();
        resolveWallCollisions(balls); // WallCol
        resolveBallCollisions(balls); // BallCol
        resolveWallCollisions(balls); // WallCol one more
    }

    private void resolveWallCollisions(List<Ball> balls) {
        for (Ball ball : balls) {
            if (ball instanceof BoundedBall) {
                CollisionDetector.WallCollision collision = CollisionDetector.checkWallCollision((BoundedBall) ball,
                        0, 0, getWidth(), getHeight());
                if (collision != null) {
                    CollisionDetector.resolveWallCollision((BoundedBall) ball, collision);
                }
            }
        }
    }

    private void resolveBallCollisions(List<Ball> balls) {
        int maxPasses = Math.max(1, balls.size() * 10);
        for (int pass = 0; pass < maxPasses; pass++) {
            boolean anyCollision = false;
            for (int i = 0; i < balls.size(); i++) {
                Ball ballA = balls.get(i);
                if (!(ballA instanceof MovableBall)) {
                    continue;
                }
                for (int j = i + 1; j < balls.size(); j++) {
                    Ball ballB = balls.get(j);
                    if (!(ballB instanceof MovableBall)) {
                        continue;
                    }
                    if (BallCollision.areColliding(ballA, ballB)) {
                        BallCollision.separateBalls(ballA, ballB);
                        BallCollision.resolveElasticCollision((MovableBall) ballA, (MovableBall) ballB);
                        anyCollision = true;
                    }
                }
            }
            if (!anyCollision) {
                break;
            }
        }
    }
}
