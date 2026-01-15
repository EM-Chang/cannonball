package com.nhnacademy.common.world.factory;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.SimpleMovableBall;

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
