package com.example.trabsemestrallpc.app;

import javafx.application.Application;
import javafx.stage.Stage;
import com.example.trabsemestrallpc.ui.MainWindow;

/**
 * Main entry point for the Mini Pascal Lexical Analyzer application.
 */
public class Launcher extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        MainWindow mainWindow = new MainWindow();
        mainWindow.show(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
