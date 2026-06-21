package com.bank.ui;

import com.bank.ui.components.SceneHelper;
import com.bank.ui.screens.HomeScreen;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        HomeScreen homeScreen = new HomeScreen(primaryStage);

        primaryStage.setTitle("Bank System - Main Menu");
        primaryStage.setScene(homeScreen.getScene());
        SceneHelper.applyCSS(primaryStage.getScene());

        primaryStage.show();

        // No need to close connection anymore - each operation uses its own connection
    }

    public static void main(String[] args) {
        launch(args);
    }
}