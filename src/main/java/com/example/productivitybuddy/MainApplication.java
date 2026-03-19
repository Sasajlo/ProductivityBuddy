package com.example.productivitybuddy;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader mainView = new FXMLLoader(MainApplication.class.getResource("main-view.fxml"));
        Scene scene = new Scene(mainView.load(), 800, 600);
        stage.setTitle("Productivity Buddy");
        stage.setScene(scene);
        stage.show();
    }
}
