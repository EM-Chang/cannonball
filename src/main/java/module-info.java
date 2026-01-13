module com.nhnacademy {
    requires static lombok;
    requires org.slf4j;
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    exports com.nhnacademy.cannongame;
    exports com.nhnacademy.cannongame.Demo;
    exports com.nhnacademy.cannongame.BoundedWorldMVP;
    exports com.nhnacademy.cannongame.MovableWorldMVP;
    exports com.nhnacademy.common;
}
