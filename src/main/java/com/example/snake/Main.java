package com.example.snake;

import com.example.snake.controller.Controller;
import com.example.snake.model.Model;
import com.example.snake.view.View;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Model model = new Model();
        View view = new View(stage);
        Controller controller = new Controller(model,view);
    }

    public static void main(String[] args) {
        launch();
    }
}