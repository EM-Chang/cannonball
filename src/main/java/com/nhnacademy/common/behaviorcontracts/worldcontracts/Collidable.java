package com.nhnacademy.common.behaviorcontracts.worldcontracts;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.CollisionAction;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Boundable;

public interface Collidable extends Boundable {
    void handleCollision(Collidable other);

    CollisionAction getCollisionAction();

    void setCollisionAction(CollisionAction action);
}
