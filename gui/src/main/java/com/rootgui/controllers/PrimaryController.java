package com.rootgui.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.rootgui.App;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

public class PrimaryController implements Initializable {

    

    @FXML
    public void switchToSecondary() throws IOException {
        App.setRoot("login");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialization code here
    }
}
