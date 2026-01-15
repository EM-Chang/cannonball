package com.nhnacademy.common.world.factory;

import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.BoundedBall;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class BallFactory {
    private static final double DEFAULT_RADIUS = 10;

    public abstract Ball createBall(Point center, double radius);

    public abstract Ball createBall(double x, double y, double radius);

    public List<Ball> createRandomBalls(int count, Bounds area) {
        if (count < 0) {
            throw new IllegalArgumentException("count must be >= 0");
        }
        if (area == null) {
            throw new IllegalArgumentException("area must not be null");
        }
        double radius = DEFAULT_RADIUS;
        double minX = area.getMinX() + radius;
        double maxX = area.getMaxX() - radius;
        double minY = area.getMinY() + radius;
        double maxY = area.getMaxY() - radius;
        if (maxX < minX || maxY < minY) {
            throw new IllegalArgumentException("area must be at least 2x radius in size");
        }

        Random random = new Random();
        List<Ball> balls = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            double x = minX + (random.nextDouble() * (maxX - minX));
            double y = minY + (random.nextDouble() * (maxY - minY));
            Ball ball = createBall(new Point(x, y), radius);
            if (ball instanceof BoundedBall) {
                ((BoundedBall) ball).setBounds(area.getMinX(), area.getMinY(),
                        area.getMaxX(), area.getMaxY());
            }
            balls.add(ball);
        }
        return balls;
    }
}
