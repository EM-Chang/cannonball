package com.nhnacademy.games.MovableWorldMVP;

import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.MovableBall;
import com.nhnacademy.common.world.MovableWorld;
import com.nhnacademy.common.geometry.Vector2D;

public class PhysicsEngine {
    private final double gravity;
    private final double friction;

    public PhysicsEngine(double gravity, double friction) {
        this.gravity = gravity;
        this.friction = friction;
    }

    public void update(MovableWorld world, double deltaTime, TrailVisualizer trailRenderer) {
        // 물리 처리 목록:
        // 1) 중력 적용
        // 2) 마찰 적용 : Simulation of air resistance
        // 3) 속도 업데이트
        // 4) 위치 이동
        // 5) 궤적 기록
        Vector2D gravityVector = new Vector2D(0, gravity);
        double frictionFactor = Math.max(0, 1 - (friction * deltaTime));
        for (Ball ball : world.getBalls()) {
            if (ball instanceof MovableBall) {
                MovableBall movableBall = (MovableBall) ball;
                // The downcast(to subtype) lets it treat the object as a MovableBall
                // so it can call methods like getVelocity(), setVelocity(), and move().

                Vector2D velocity = movableBall.getVelocity();
                velocity = velocity.add(gravityVector.multiply(deltaTime));
                velocity = velocity.multiply(frictionFactor);

                movableBall.setVelocity(velocity);
                movableBall.move(deltaTime);
                trailRenderer.addRecord(movableBall);
            }
        }
    }
}
