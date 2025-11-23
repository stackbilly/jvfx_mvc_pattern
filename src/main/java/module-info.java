module com.stakbilly.jvfx_mvc_pattern {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.stakbilly.jvfx_mvc_pattern to javafx.fxml;
    exports com.stakbilly.jvfx_mvc_pattern;
    exports com.stakbilly.jvfx_mvc_pattern.controller;
    opens com.stakbilly.jvfx_mvc_pattern.controller to javafx.fxml;
}