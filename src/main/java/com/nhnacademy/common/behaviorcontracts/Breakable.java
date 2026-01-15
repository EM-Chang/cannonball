package com.nhnacademy.common.behaviorcontracts;

public interface Breakable {
    void hit(int damage);
    boolean isBroken();
    int getPoints();
}
