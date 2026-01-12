module com.nhnacademy {
    requires static lombok;
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    exports com.nhnacademy.cannongame;
    exports com.nhnacademy.common;
}
