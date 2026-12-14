package org.example;

import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class MainJavaFX extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage){
        Label label = new Label();

        TextArea textArea = new TextArea();
        Button button = new Button("Добавить описание");

        button.setOnAction(event -> {
            label.setText(textArea.getText());
        });

        FlowPane flowPane = new FlowPane(Orientation.VERTICAL);
        flowPane.getChildren().addAll(textArea, button, label);

        Scene scene = new Scene(flowPane, 500, 400);


        stage.setScene(scene);
        stage.setTitle("file-notes");
        stage.setWidth(500);
        stage.setHeight(400);
        stage.show();
    }
}
