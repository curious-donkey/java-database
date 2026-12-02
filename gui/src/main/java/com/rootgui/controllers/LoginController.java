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
public class LoginController implements Initializable {
   
    

    @FXML
    private TextField usernameField;

    @FXML
    private TextField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Button registerButton;

    private static String rootUsername;
    private static String rootPassword;



    @FXML
    public void login() throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();
        
        boolean hasAccess = RootInterface.verifyRootAccess(username, password);
        if (hasAccess == true) {
            rootUsername = username;
            rootPassword = password;
            App.setRoot("main");
        } else {
            System.out.println("Login failed. Invalid username or password.");
        }
    }



    @FXML
    public void register() throws IOException {
        App.setRoot("register");
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialization code here
    }

    public static String getRootUsername() {
        return rootUsername;
    }

    public static String getRootPassword() {
        return rootPassword;
    }


}

