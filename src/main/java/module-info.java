module com.nhnacademy {
    requires static lombok;
    requires org.slf4j;
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    exports com.nhnacademy.Demos.SmallDemo;
    exports com.nhnacademy.Demos.BoundedWorldMVP;
    exports com.nhnacademy.Demos.MovableWorldMVP;
    exports com.nhnacademy.Demos.SimpleWorldMVP;
    exports com.nhnacademy.games.breakout;
    exports com.nhnacademy.games.breakout.studyLab;
    exports com.nhnacademy.games.cannonball;
    exports com.nhnacademy.Demos.GameWithInputManagerMVP;
    exports com.nhnacademy.common.behaviorcontracts.gamecontracts;
    exports com.nhnacademy.common.behaviorcontracts.worldcontracts;
    exports com.nhnacademy.common.geometry;
    exports com.nhnacademy.common.internalPhysics;
    exports com.nhnacademy.common.render;
    exports com.nhnacademy.common.world;
    exports com.nhnacademy.common.world.Balls;
    exports com.nhnacademy.common.world.staticForWorld;
    exports com.nhnacademy.common.studyLab.factory;
    exports com.nhnacademy.common.externalEffect;
    exports com.nhnacademy.common.studyLab;
}
