package com.nhnacademy.common.behaviorcontracts;

public interface Collidable extends Boundable {
    void handleCollision(Collidable other);

    CollisionAction getCollisionAction();

    void setCollisionAction(CollisionAction action);
}
