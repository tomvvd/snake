package com.example.snake.controller;

import com.example.snake.model.Model;
import com.example.snake.view.View;

public class Controller {
    private Model model;
    private  View view;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
    }
}
