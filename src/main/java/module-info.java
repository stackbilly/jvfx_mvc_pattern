module com.stakbilly.jvfx_mvc_pattern {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.stakbilly.jvfx_mvc_pattern to javafx.fxml;
    exports com.stakbilly.jvfx_mvc_pattern;
}