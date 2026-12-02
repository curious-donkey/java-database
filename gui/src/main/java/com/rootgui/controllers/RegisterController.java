package com.rootgui.controllers;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.rootgui.App;
import com.rootgui.RootInterface;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
public class RegisterController implements Initializable {

    @FXML
    private TextField usernameField;

    @FXML
    private TextField passwordField;

    @FXML
    private TextField emailField;

    @FXML
    private Button registerButton;

    @FXML
    private Button cancelButton;

    @FXML
    public void register() throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String email = emailField.getText();

        RootInterface.setupNewRootUser(username, password, email);
        App.setRoot("login");
    }

    @FXML
    public void cancel() throws IOException {
        App.setRoot("login");
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialization code here
    }
}
