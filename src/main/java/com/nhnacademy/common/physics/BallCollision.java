package com.nhnacademy.common.physics;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.MovableBall;

public final class BallCollision {
    private BallCollision() {
    }

    public static boolean areColliding(Ball ball1, Ball ball2) {
        if (ball1 == null || ball2 == null) {
            throw new IllegalArgumentException("balls must not be null");
        }
        double distance = ball1.getCenter().distanceTo(ball2.getCenter());
        return distance < (ball1.getRadius() + ball2.getRadius());
    }

    public static void resolveElasticCollision(MovableBall ball1, MovableBall ball2) {
        if (ball1 == null || ball2 == null) {
            throw new IllegalArgumentException("balls must not be null");
        }
        // 1) 두 공의 중심 차이로 충돌 법선 계산
        Point p1 = ball1.getCenter();
        Point p2 = ball2.getCenter();
        Vector2D delta = p2.subtract(p1);
        double distance = delta.magnitude();
        if (distance == 0) {
            delta = new Vector2D(1, 0);
            distance = 1;
        }
        Vector2D normal = delta.multiply(1.0 / distance);

        // 2) 상대 속도를 법선에 투영해 접근 중인지 확인
        Vector2D v1 = ball1.getVelocity();
        Vector2D v2 = ball2.getVelocity();
        Vector2D relativeVelocity = v2.subtract(v1);
        double velocityAlongNormal = relativeVelocity.dot(normal);
        if (velocityAlongNormal >= 0) {
            // 3) 서로 멀어지는 중이면 처리하지 않음
            return;
        }

        // 4) 반지름을 질량처럼 사용해 충격량 계산
        double m1 = ball1.getRadius();
        double m2 = ball2.getRadius();
        double impulse = (2 * velocityAlongNormal) / (m1 + m2);

        // 5) 충격량으로 두 공의 속도를 갱신
        Vector2D v1After = v1.add(normal.multiply(impulse * m2));
        Vector2D v2After = v2.subtract(normal.multiply(impulse * m1));
        ball1.setVelocity(v1After);
        ball2.setVelocity(v2After);
    }

    public static void separateBalls(Ball ball1, Ball ball2) {
        if (ball1 == null || ball2 == null) {
            throw new IllegalArgumentException("balls must not be null");
        }
        // 1) 두 공의 중심 차이 벡터 계산
        Point p1 = ball1.getCenter();
        Point p2 = ball2.getCenter();
        Vector2D delta = p2.subtract(p1);
        double distance = delta.magnitude();
        if (distance == 0) {
            delta = new Vector2D(1, 0);
            distance = 1;
        }

        // 2) 겹침 정도(반지름 합 - 거리) 계산
        double overlap = (ball1.getRadius() + ball2.getRadius()) - distance;
        if (overlap <= 0) {
            // 3) 겹침이 없으면 종료
            return;
        }

        // 4) 법선 방향으로 겹침을 반씩 나눠 양쪽으로 이동
        Vector2D normal = delta.multiply(1.0 / distance);
        Vector2D correction = normal.multiply(overlap / 2.0);
        // 5) 결과적으로 두 공이 더 이상 겹치지 않게 함
        ball1.moveTo(p1.add(correction.multiply(-1)));
        ball2.moveTo(p2.add(correction));
    }
}
