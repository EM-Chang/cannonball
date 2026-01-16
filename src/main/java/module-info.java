module com.nhnacademy {
    requires static lombok;
    requires org.slf4j;
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    exports com.nhnacademy.games.SmallDemo;
    exports com.nhnacademy.games.BoundedWorldMVP;
    exports com.nhnacademy.games.MovableWorldMVP;
    exports com.nhnacademy.games.breakout;
    exports com.nhnacademy.games.breakout.studyLab;
    exports com.nhnacademy.games.cannonPlay;
    exports com.nhnacademy.games.GameWithInputManagerMVP;
    exports com.nhnacademy.common.behaviorcontracts.gamecontracts;
    exports com.nhnacademy.common.behaviorcontracts.worldcontracts;
    exports com.nhnacademy.common.geometry;
    exports com.nhnacademy.common.physics;
    exports com.nhnacademy.common.render;
    exports com.nhnacademy.common.world;
    exports com.nhnacademy.common.world.Balls;
    exports com.nhnacademy.common.world.staticForWorld;
    exports com.nhnacademy.common.studyLab.factory;
    exports com.nhnacademy.common.externalEffect;
    exports com.nhnacademy.common.studyLab;
}
