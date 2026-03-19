package com.example.productivitybuddy.controllers;

import javafx.fxml.FXML;

public class MainViewController {

    @FXML
    protected void onSaveClick() {
        IO.println("Save");
    }

    @FXML
    protected void onLoadClick() {
        IO.println("Load");
    }

    @FXML
    protected void onShutdownClick() {
        IO.println("Shutdown");
    }
}
