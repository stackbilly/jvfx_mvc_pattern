package com.stakbilly.jvfx_mvc_pattern;


import com.stakbilly.jvfx_mvc_pattern.view.PersonView;
import com.stakbilly.jvfx_mvc_pattern.controller.PersonController;
import com.stakbilly.jvfx_mvc_pattern.model.Person;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class PersonApp extends Application {
    @Override
    public void start(Stage stage) {
        Person model = new Person();
        String dateFormat = "MM/dd/yyyy";
        PersonView view = new PersonView(model, dateFormat);
        // Must set the scene before creating the presenter that uses
        // the scene to listen for the focus change
        Scene scene = new Scene(view);
        PersonController presenter = new PersonController(model, view);
        view.setStyle("-fx-padding: 10;" +
                        "-fx-border-style: solid inside;" +
                        "-fx-border-width: 2;" +
                "-fx-border-insets: 5;" +
                        "-fx-border-radius: 5;" +
                        "-fx-border-color: blue;");
        stage.setScene(scene);
        stage.setTitle("Person Management");
        stage.show();
    }
}