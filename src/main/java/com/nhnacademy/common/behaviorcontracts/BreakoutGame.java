package com.nhnacademy.common.behaviorcontracts;

public interface BreakoutGame {
    void expandPaddle(double factor, double duration);
    void createMultiBalls();
    void addLife();
    void enableLaser(double duration);
    void slowBall(double duration);
    void enableStickyPaddle(double duration);
}
