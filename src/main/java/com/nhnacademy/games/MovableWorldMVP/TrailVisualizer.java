package com.nhnacademy.games.MovableWorldMVP;

import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.MovableBall;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.world.World;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class TrailVisualizer {
    private final int maxTrailPoints;
    private final double speedScale;
    private final Map<MovableBall, Deque<Point>> trails = new IdentityHashMap<>();
    // Deque(double‑ended queue) is used as a queue

    public TrailVisualizer(int maxTrailPoints, double speedScale) {
        this.maxTrailPoints = maxTrailPoints;
        this.speedScale = speedScale;
    }

    public void addRecord(MovableBall ball) {
        Deque<Point> trail = trails.computeIfAbsent(ball, ignored -> new ArrayDeque<>());
        // <ball, new Deque<Point>>
        trail.addLast(ball.getCenter());
        while (trail.size() > maxTrailPoints) {
            trail.removeFirst();
        }
    }

    public void remove(MovableBall ball) {
        if (ball == null) {
            throw new IllegalArgumentException("ball must not be null");
        }
        trails.remove(ball);
    }

    // It scans the current balls and deletes inactive ones.
    public void prune(World world) {
        if (world == null) {
            throw new IllegalArgumentException("world must not be null");
        }
        Set<MovableBall> active = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Ball ball : world.getBalls()) {
            if (ball instanceof MovableBall) {
                active.add((MovableBall) ball);
            }
        }
        trails.keySet().removeIf(ball -> !active.contains(ball));
    }

    public void draw(GraphicsContext gc) {
        for (Map.Entry<MovableBall, Deque<Point>> entry : trails.entrySet()) {
            MovableBall ball = entry.getKey();
            Deque<Point> trail = entry.getValue();
            if (trail.size() < 2) {
                // With fewer than 2 points there’s no line segment to draw,
                continue;
            }
            double speed = ball.getVelocity().magnitude();
            double ratio = Math.min(1.0, speed / speedScale);
            Color trailColor = Color.hsb(240 - (240 * ratio), 1.0, 1.0, 0.5);
            // hue : 240 - (240 * ratio)
            gc.setStroke(trailColor);
            Point previous = null;
            for (Point point : trail) {
                if (previous != null) {
                    gc.strokeLine(previous.getX(), previous.getY(), point.getX(), point.getY());
                }
                previous = point;
            }
        }
    }
}
