package com.nhnacademy.common.behaviorcontracts.worldcontracts;

public interface Breakable {
    void hit(int damage);
    boolean isBroken();
    int getPoints();
}
