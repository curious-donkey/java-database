package com.rootgui.database.storage;

import java.util.HashMap;


public class MainDataBase {


    private static String rootUser;
    private static String rootPassword;
    private static String rootEmail;


    public static void updateRootPassword(String newPassword) {
        rootPassword = newPassword;
    }



    private final String databaseName;
    
    
    private static Users users;
    private static UserDataBaseset userDataBases;
    private static LogsDataBase logsDataBase;
    private static AuthorityBox authorityBox;

    public MainDataBase(String databaseName) {
        this.databaseName = databaseName;
    }
    
    public String getDatabaseName() {
        return databaseName;
    }
    
    public static String getRootEmail() {
        return rootEmail;
    }

    public void createSystemDataBases() {
        
         authorityBox = new AuthorityBox("PlaceHolder", "root", "root");

        users = new Users();
        
        Users.initialize("PlaceHolder");
            // This holds data about the users in the system
            // This could include information such as usernames, passwords, and roles for each user.
                // as well as any databases that the user owns or has access to.



        userDataBases = new UserDataBaseset();
            // This is the set of databases owned or accessible by individual users


        logsDataBase = new LogsDataBase();
            // This holds logs and etc

       
            // This represents the authority box for managing authority tokens and credentials.
        
        
    }

    public boolean loadSystemDataBases() {
        // Implementation for loading system databases would go here.
        // Return true if system databases were successfully loaded, false otherwise.
        // This involves reading from a set of files that store the system database information.
        return Users.isInitialized() && userDataBases != null && logsDataBase != null;
    }
    
    
    public void initialize() {
        if (this.loadSystemDataBases() == false){
            this.createSystemDataBases();
        }
        else {
            this.loadSystemDataBases();
        }
        


    }

    public void close() {
        // Implementation for closing the main database would go here.
        // intended for saving the state of the main database and its system databases before shutting down the application.
    }
    
    public static void initializeRootUser(String rootUser, String rootPassword, String rootEmail) {
        MainDataBase.rootUser = rootUser;
        MainDataBase.rootPassword = rootPassword;
        MainDataBase.rootEmail = rootEmail;
    }

    public static HashMap readRootCredentialsFromFile() {
        HashMap<String, String> credentials = new HashMap<>();
        // Read root credentials from a file and populate the credentials HashMap

        return credentials;
    }

    public static boolean authenticateRootUser(String rootUser, String rootPassword) {
        if (MainDataBase.rootUser == null) {
            return false;
        }
        else {
            return MainDataBase.rootUser.equals(rootUser) && MainDataBase.rootPassword.equals(rootPassword);
        }
    }

    public static Users getUsers() {
        return users;
    }
    public static UserDataBaseset getUserDataBases() {
        return userDataBases;
    }

    public static LogsDataBase getLogsDataBase() {
        return logsDataBase;
    }
    
    public static AuthorityBox getAuthorityBox() {
        return authorityBox;
    }


}
