package com.nhnacademy.common.world;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.render.DrawingContext;
import lombok.Getter;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class World {
    @Getter
    private final int width;
    @Getter
    private final int height;

    private final List<Ball> balls = new ArrayList<>();

    public World(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("width and height must be > 0");
        }
        this.width = width;
        this.height = height;
    }

    public void add(Ball ball) {
        validateBallNotNull(ball);
        Point center = ball.getCenter();
        if (center == null) {
            throw new IllegalArgumentException("ball center must not be null");
        }
        if (!isInBounds(ball)) {
            throw new IllegalArgumentException("ball must fit within world bounds");
        }
        balls.add(ball);
    }

    public void remove(Ball ball) {
        validateBallNotNull(ball);
        if (!balls.contains(ball)) {
            throw new NoSuchElementException("ball not found in world");
        }
        balls.remove(ball);
    }

    public List<Ball> getBalls() {
        return new ArrayList<>(balls); // Callers can’t change the list inside World
    }

    public int getBallCount() {
        return balls.size();
    }

    public void clear() {
        balls.clear();
    }

    public void draw(DrawingContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        gc.clearRect(0, 0, width, height);
        for (Ball ball : balls) {
            if (ball instanceof PaintableBall) {
                ((PaintableBall) ball).draw(gc);
            }
        }
    }

    private boolean isInBounds(Ball ball) {
        Point center = ball.getCenter();
        double radius = ball.getRadius();
        double left = center.getX() - radius;
        double top = center.getY() - radius;
        double right = center.getX() + radius;
        double bottom = center.getY() + radius;

        return left >= 0 && top >= 0 && right <= width && bottom <= height;
    }

    private void validateBallNotNull(Ball ball) {
        if (ball == null) {
            throw new IllegalArgumentException("ball must not be null");
        }
    }
}
