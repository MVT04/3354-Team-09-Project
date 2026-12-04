package com.example.passmanager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


public class PasswordManagerApp extends Application {

    private static Stage primaryStage;

   /* @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PasswordManagerApp.class.getResource("create-vault-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    } */

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        stage.setTitle("Password Manager");
        showCreateVault();   // starting scene for now
        stage.show();
    }

    // Scene switching methods the controllers can call
    public static void showCreateVault() {
        switchScene("create-vault-view.fxml");
    }

    public static void showLogin() {
        switchScene("login-view.fxml");
    }

    public static void showVault() {
        switchScene("vault-view.fxml");
    }


    private static void switchScene(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(PasswordManagerApp.class.getResource(fxmlFile));
            Scene scene = new Scene(loader.load(), 800, 500);
            primaryStage.setScene(scene);
        } catch (IOException e) {
            throw new RuntimeException("Could not load " + fxmlFile, e);
        }
    }

    public static void main(String[] args) {
        launch();
    }
}