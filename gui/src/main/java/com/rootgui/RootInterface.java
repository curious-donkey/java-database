package com.rootgui;

import java.util.ArrayList;

import com.rootgui.database.databaseprotocol.GeneralInterface;
import com.rootgui.database.storage.MainDataBase;
import com.rootgui.database.storage.UserDataBaseset;
import com.rootgui.database.storage.Users;

public interface RootInterface extends GeneralInterface {

    // primarily intended for user management tasks by the root user
    // not intended for database management tasks at this time
    // but it may be extended in the future to include database management tasks as well
    // the main reason for that is just to avoid scope creep and so a finished project can be delivered in a timely manner
        // (the scope of the gui code was starting to bother me)

    public static boolean verifyRootAccess(String username, String password) {
        return MainDataBase.authenticateRootUser(username, password);
    }

    public static void setupNewRootUser(String username, String password, String email) {
        MainDataBase.initializeRootUser(username, password, email);
    }

    public static void changeRootPassword(String username, String oldPassword, String newPassword) {
        if (verifyRootAccess(username, oldPassword) == true) {
            MainDataBase.updateRootPassword(newPassword);
        } else {
            System.out.println("Invalid root credentials");
        }
    }

    public static void deleteUser(String username, String rootUsername, String rootPassword) {
        if (verifyRootAccess(rootUsername, rootPassword) == true) {
            Users.deleteUser(username, username, rootPassword);
            deleteUserDataSpace(username, rootUsername, rootPassword);
        } else {
            System.out.println("Invalid root credentials");
        }
    }

    public static void deleteUserDataSpace(String username, String rootUsername, String rootPassword) {
        if (verifyRootAccess(rootUsername, rootPassword) == true) {
            UserDataBaseset.removeUserDataSpace(username, username, rootPassword);
        } else {
            System.out.println("Invalid root credentials");
        }
    }

    public static void suspendUser(String username, String rootUsername, String rootPassword) {
        if (verifyRootAccess(rootUsername, rootPassword) == true) {
            Users.suspendUser(username, rootUsername, rootPassword);
        } else {
            System.out.println("Invalid root credentials");
        }
    }


    public static void resetUserPassword(String username, String rootUsername, String rootPassword) {
        if (verifyRootAccess(rootUsername, rootPassword) == true) {
            sendPasswordResetNotification(Users.resetUserPassword(username), Users.getUserEmail(username));
                // stub method
                // requires a connection be setup with an email api

        } else {
            System.out.println("Invalid root credentials");
        }
    }


    public static ArrayList<String> listUsers(String rootUsername, String rootPassword) {
        if (verifyRootAccess(rootUsername, rootPassword) == true) {
            return Users.listUsers();
        } else {
            System.out.println("Invalid root credentials");
        }
        return new ArrayList<>();
    }

    public static void resetRootPassword() {
        String rootEmail = MainDataBase.getRootEmail();
        sendPasswordResetNotification(rootEmail);
    }

    private static void sendPasswordResetNotification(String resetUserPassword, Object userEmail) {
        // stub method
        // requires a connection be setup with an email api
        // intent is to connect this to the apache james mail server for sending emails
    }

    private static void sendPasswordResetNotification(String rootUserEmail) {
        // stub method
        // requires a connection be setup with an email api
        // intent is to connect this to the apache james mail server for sending emails
    }

}
