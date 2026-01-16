package com.nhnacademy.common.behaviorcontracts.worldcontracts;



public interface Collidable extends Boundable {
    enum CollisionAction {
        BOUNCE,
        DESTROY,
        STOP,
        PASS,
        CUSTOM
    }

    void handleCollision(Collidable other);

    CollisionAction getCollisionAction();

    void setCollisionAction(CollisionAction action);
}
