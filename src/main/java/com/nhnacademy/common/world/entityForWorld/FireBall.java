package com.nhnacademy.common.world.entityForWorld;

import com.nhnacademy.common.behaviorcontracts.Breakable;
import com.nhnacademy.common.behaviorcontracts.Collidable;
import com.nhnacademy.common.geometry.Point;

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
