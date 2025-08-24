package com.example.snake.view;

import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class View {
    private Stage stage;
    public View(Stage stage) {
        HBox hBox = new HBox(20);
        Scene scene = new Scene(hBox);
        stage.setScene(scene);
        stage.setTitle("Snake");
        stage.show();
    }
}
