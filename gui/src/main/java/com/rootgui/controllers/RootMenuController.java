package com.rootgui.controllers;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.rootgui.App;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
public class RootMenuController implements Initializable {
    
    @FXML
    private Button logoutButton;

    @FXML
    private Button databasesButton;

    @FXML
    private Button manageUsersButton;

    @FXML
    private Button logsButton;

    

    



    @FXML
    public void openDatabases() throws IOException {
        System.out.println("Opening Databases...");
    }
        // stub for now
        // intent is there, but implementation will have to be added later



    @FXML
    public void manageUsers() throws IOException {
        App.setRoot("list-users");
    }
        // implementated currently
        // this section is fully functional for managing users


    @FXML
    public void viewLogs() throws IOException {
        System.out.println("Viewing Logs...");
    }
        // stub for now
        // intent is there, but implementation will have to be added later

    @FXML
    public void logout() throws IOException {
        App.setRoot("login");
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialization code here
    }
}
