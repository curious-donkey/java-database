package com.rootgui;

import java.io.IOException;

import com.rootgui.database.DatabaseThread;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {
    // This app is now in a version 1.0 state
    // There are a lot of features and improvements planned for future versions
    // but it currently provides the core functionality needed for version 1.0



    private static Scene scene;

    

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setScene(scene);
        stage.show();
        
        
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        DatabaseThread databaseThread = new DatabaseThread();
        databaseThread.start();
        launch();   
        if (databaseThread != null) {
            databaseThread.shutdownServer();
        }
    }

}