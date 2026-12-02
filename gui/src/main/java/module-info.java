module com.rootgui {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.rootgui to javafx.fxml;
    exports com.rootgui;
    exports com.rootgui.database.databaseprotocol;
    exports com.rootgui.database.storage;
    exports com.rootgui.database.socketnetworking.declumpgroup;
    exports com.rootgui.controllers;

    opens com.rootgui.controllers to javafx.fxml;
    exports com.rootgui.database;
    
}
