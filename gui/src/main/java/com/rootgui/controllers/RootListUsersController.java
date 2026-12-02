package com.rootgui.controllers;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import com.rootgui.App;
import com.rootgui.RootInterface;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
public class RootListUsersController implements Initializable {
    
    @FXML
    public Button logoutButton;

    @FXML
    public Button suspendButton;

    @FXML
    public Button deleteButton;
    

    @FXML
    public ListView<String> userListView;

    @FXML
    public Button mainMenuButton;

    @FXML
    public void logout() throws IOException {
        App.setRoot("login");
    }

    @FXML
    public void mainMenu() throws IOException {
        App.setRoot("main");
    }

    @FXML
    public void suspendUser() {
        // Implementation to suspend the selected user
    }

    @FXML
    public void deleteUser() {
        // Implementation to delete the selected user
    }

    
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Populate the choiceBox and tableView with data
        ObservableList<String> users = FXCollections.observableArrayList();
        ArrayList<String> userArray = RootInterface.listUsers(LoginController.getRootUsername(), LoginController.getRootPassword());
        // Populate the users list with data
        if (userArray != null && !userArray.isEmpty()) {
            users.addAll(userArray);
            userListView.getItems().addAll(users);
        }
        else {
            userListView.getItems().add("No users found.");
        }
        
        
    }

}
