package com.nhnacademy.common.studyLab;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Breakable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.world.Balls.Ball;

public class FireBall extends Ball {
    private boolean piercing = true;

    public FireBall(Point center, double radius) {
        super(center, radius);
    }

    public FireBall(double x, double y, double radius) {
        this(new Point(x, y), radius);
    }

    public void setPiercing(boolean piercing) {
        this.piercing = piercing;
    }

    public boolean isPiercing() {
        return piercing;
    }

    @Override
    public void handleCollision(Collidable other) {
        if (other instanceof Breakable) {
            ((Breakable) other).hit(2);
            if (!piercing) {
                super.handleCollision(other);
            }
            return;
        }
        super.handleCollision(other);
    }
}
