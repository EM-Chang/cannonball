package com.nhnacademy.common.world;

import com.nhnacademy.common.internalPhysics.ToBallCollision;
import com.nhnacademy.common.internalPhysics.ToWallCollision;
import com.nhnacademy.common.world.Balls.Ball;
import com.nhnacademy.common.world.Balls.BoundedBall;
import com.nhnacademy.common.world.Balls.MovableBall;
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
        resolveToBallCollisions(balls); // BallCol
        resolveWallCollisions(balls); // WallCol one more
    }

    private void resolveWallCollisions(List<Ball> balls) {
        for (Ball ball : balls) {
            if (ball instanceof BoundedBall) {
                ToWallCollision.WallCollision collision = ToWallCollision.checkWallCollision((BoundedBall) ball,
                        0, 0, getWidth(), getHeight());
                if (collision != null) {
                    ToWallCollision.resolveWallCollision((BoundedBall) ball, collision);
                }
            }
        }
    }

    private void resolveToBallCollisions(List<Ball> balls) {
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
                    if (ToBallCollision.areColliding(ballA, ballB)) {
                        ToBallCollision.separateBalls(ballA, ballB);
                        ToBallCollision.resolveElasticCollision((MovableBall) ballA, (MovableBall) ballB);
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
