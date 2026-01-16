package com.nhnacademy.common.behaviorcontracts.gamecontracts;

public interface BreakoutGameContext {
    void expandPaddle(double factor, double duration);
    void createMultiBalls();
    void addLife();
    void enableLaser(double duration);
    void slowBall(double duration);
    void enableStickyPaddle(double duration);
}
