package com.nhnacademy.common.studyLab.factory;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.world.Balls.Ball;
import com.nhnacademy.common.world.Balls.SimpleMovableBall;

public class SimpleBallFactory extends BallFactory {

    @Override
    public Ball createBall(Point center, double radius) {
        return new SimpleMovableBall(center, radius);
    }

    @Override
    public Ball createBall(double x, double y, double radius) {
        return createBall(new Point(x, y), radius);
    }
}
