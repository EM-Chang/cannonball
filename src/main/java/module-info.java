module com.nhnacademy {
    requires static lombok;
    requires org.slf4j;
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    exports com.nhnacademy.cannongame.SmallDemo;
    exports com.nhnacademy.cannongame.BoundedWorldMVP;
    exports com.nhnacademy.cannongame.MovableWorldMVP;
    exports com.nhnacademy.common.behaviorcontracts;
    exports com.nhnacademy.common.geometry;
    exports com.nhnacademy.common.physics;
    exports com.nhnacademy.common.render;
    exports com.nhnacademy.common.world;
}
