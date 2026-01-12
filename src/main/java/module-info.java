module com.nhnacademy {
    requires static lombok;
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens com.nhnacademy to javafx.fxml;

    exports com.nhnacademy.cannongame;
}
