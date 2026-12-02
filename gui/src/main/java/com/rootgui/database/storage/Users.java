package com.rootgui.database.storage;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
public class Users {



    private static final ArrayList<String> userColumns = new ArrayList<>();
    private static String authority;
    private static boolean isStarted;


    private static Table usersTable;

    public static void initialize(String authority) {
        Users.authority = authority;
        userColumns.add("username");
        userColumns.add("password");
        userColumns.add("token");
        userColumns.add("token-status");
        userColumns.add("status"); // Added status column for user suspension management
        ArrayList<String> primaryKeyColumns = new ArrayList<>(List.of("username", "token"));
        usersTable = new Table("users", userColumns, primaryKeyColumns);
        isStarted = true;
    }


    public static void updateAuthority(String newAuthority) {
        authority = newAuthority;
    }

    public static String getAuthority() {
        return authority;
    }


    public static void createUser(String username, String password, String root, String rootPassword) {
        // Implementation for creating a new user would go here.
        if (root == null || rootPassword == null) {
            System.out.println("Root credentials are required to create a user.");
        }
        else {
            if (MainDataBase.authenticateRootUser(root, rootPassword) == true) {
                if (!verifyUniqueIDDoesNotAlreadyExist(username)) {
                    System.out.println("User already exists.");
                }
                else {
        ConcurrentHashMap<String, String> rowData = new ConcurrentHashMap<>();

        rowData.put("status", "active"); // Set default status to active
        rowData.put("token", ""); // Initialize token as empty
        rowData.put("token-status", "inactive"); // Initialize token status as inactive



        rowData.put("username", username);
        rowData.put("password", password);
        usersTable.addRow(rowData);
            }
            
        }
    else {
        System.out.println("Root credentials are required to create a user.");
        }
    
        }
    }

    private static boolean verifyUniqueIDDoesNotAlreadyExist(String username) {
        ConcurrentHashMap<String, String> row = usersTable.getRow(username, "username");
        return row.isEmpty();
    }



    public static void deleteUser(String username, String root, String rootPassword) {
        // Implementation for deleting a user would go here.
        if (root == null || rootPassword == null) {
            System.out.println("Root credentials are required to delete a user.");
        }
        else {
            if (MainDataBase.authenticateRootUser(root, rootPassword) == true){
                System.out.println("Root credentials are valid.");
                // Find the row by username and delete it
                ConcurrentHashMap<String, String> row = usersTable.getRow(username, usersTable.getPrimaryKeyColumn());
                if (!row.isEmpty()) {
                    String rowNumber = row.get("rowNumber");
                    usersTable.deleteRow(rowNumber, "rowNumber");
                }
            }
        
        }
    }

    public static void updateUserPassword(String username, String newPassword) {
        // Implementation for updating a user's password would go here.
        if (authenticateUser(username, newPassword) == true) {

        }
        else {
            System.out.println("Authentication failed. Cannot update password.");
        }

    }

    public static void resetUserPassword(String username, String newPassword, String root, String rootPassword) {
        // Implementation for resetting a user's password would go here.
        if (root == null || rootPassword == null) {
            System.out.println("Root credentials are required to reset a user's password.");
            return;
        }
        if (MainDataBase.authenticateRootUser(root, rootPassword) == true) {
            System.out.println("Root credentials are valid.");
            ConcurrentHashMap<String, String> row = usersTable.getRow(username, usersTable.getPrimaryKeyColumn());
            if (!row.isEmpty()) {
                ConcurrentHashMap<String, String> updatedRow = usersTable.getRow(username, "username");
                updatedRow.put("password", newPassword);
                
                usersTable.updateRow(username, "username", updatedRow);
            }
        }
        else {
            System.out.println("Invalid root credentials. Cannot reset password.");
        }
    }



    public static boolean authenticateUser(String username, String password) {
        // Implementation for authenticating a user would go here.
        ConcurrentHashMap<String, String> row = usersTable.getRow(username, usersTable.getPrimaryKeyColumn());
        if (row != null && username.equals(row.get("username")) && password.equals(row.get("password"))) {
            return true;
        }



        return false;
    }

    public static String generateToken(String username, String password) {
        // Implementation for generating a token would go here.
        if (authenticateUser(username, password) == true) {
            String token = java.util.UUID.randomUUID().toString();
            enterToken(token, username, password);
            return token;
        } else {
            return null;
        }
    }

    public static boolean authenticateToken(String token, String username, String password) {
        // Implementation for authenticating a token would go here.
        if (token == null || token.isEmpty()) {
            return false;
        }
        else if (verifyUniqueIDDoesNotAlreadyExist(token) == false) {
            return false;
        }
        else if (authenticateUser(username, password) == false) {
            return false;
        }
        else {
            System.out.println("Token is valid.");
            enterToken(token, username, password);
            return true;
        }
    }

    public static boolean verifyTokenOwnership(String token, String username) {
        // Implementation for verifying token ownership would go here.
        ConcurrentHashMap<String, String> row = usersTable.getRow(token, "token");
        if (row != null && username.equals(row.get("username"))) {
            return true;
        }
        return false;
    }


    public static void revokeToken(String token, String authority) {
        // Implementation for revoking a token would go here.
        // this is for booting a user out by revoking their token
        // lore drop: users will never directly authenticate with the database, they will always go through the authority system
            // so the authority would control the revocation of tokens for other users
            // and they will get their tokens through the authority system.
            // then they can talk to the database with their token
        
        if (authority == null || authority.isEmpty()) {
            System.out.println("Authority is required.");
            return;
        }
        else if (verifyAuthority(authority) == false) {
            System.out.println("Invalid authority.");
            return;
        }
        else {
        ConcurrentHashMap<String, String> row = usersTable.getRow(token, "token");
        if (row != null) {
            
            ConcurrentHashMap<String, String> updatedRow = row;
            updatedRow.put("token-status", "revoked");
            usersTable.updateRow(token, "token", updatedRow);
        }
        }
    }

    private static boolean verifyAuthority(String authority2) {
        // Implementation for verifying authority would go here.
        if (authority2 == null || authority2.isEmpty()) {
            return false;
        } else if (authority2.equals(authority) == false) {
            return false;
        }else {
        // Add your logic to verify the authority here.
        // For now, let's assume any non-empty authority is valid.
        return true;
        }
    }


    public static void revokeToken(String token) {
        // this is for a user to end their own token session
        ConcurrentHashMap<String, String> row = usersTable.getRow(token, "token");
        if (row != null) {
            
            ConcurrentHashMap<String, String> updatedRow = row;
            updatedRow.put("token-status", "expired");
            usersTable.updateRow(token, "token", updatedRow);
        }
    }


    public static void enterToken(String token, String username, String password) {
        // Implementation for entering a token would go here.
        ConcurrentHashMap<String, String> row = usersTable.getRow(username, "username");
        if (row != null) {
        
            if (authenticateUser(username, password) == false) {
            System.out.println("Authentication failed.");
            
            }  else if (authenticateUser(username, password) == true) {
                ConcurrentHashMap<String, String> updatedRow = row;
            updatedRow.put("token-status", "active");
            updatedRow.put("token", token);
            usersTable.updateRow(username, "username", updatedRow);
                }
            }    
        else {
            System.out.println("User not found.");
            }
    }
    

    public static String getTokenStatus(String token) {
        ConcurrentHashMap<String, String> row = usersTable.getRow(token, "token");
        if (row != null) {
            return row.get("token-status");
        }
        System.out.println("Token not found.");
        return null;
        
    }

    public static boolean isInitialized() {
        return isStarted;
    }

    public static void suspendUser(String username, String rootUsername, String rootPassword) {
        if (MainDataBase.authenticateRootUser(rootUsername, rootPassword) == false) {
            System.out.println("Authentication failed for root user.");
            
        }
        else {
        System.out.println("Authentication successful for root user.");
        
    
        ConcurrentHashMap<String, String> row = usersTable.getRow(username, "username");
        if (row != null) {
            
            ConcurrentHashMap<String, String> updatedRow = row;
            updatedRow.put("status", "suspended");
            usersTable.updateRow(username, "username", updatedRow);
            }
        }
    
    }

    public static ArrayList<String>  listUsers() {
        ArrayList<String> users = new ArrayList<>();
        for (ConcurrentHashMap<String, String> row : usersTable.getAllRows()) {
            users.add(row.get("username"));
        }
        return users;
    }

    public static String resetUserPassword(String username) {
        ConcurrentHashMap<String, String> row = usersTable.getRow(username, "username");
        if (row != null) {
            
            ConcurrentHashMap<String, String> updatedRow = row;
            String newPassword = generateNewPassword();
            updatedRow.put("password", newPassword); // Replace with actual new password logic
            usersTable.updateRow(username, "username", updatedRow);

            return newPassword;


        } else {
            return null;
        }
    }


    public static Object getUserEmail(String username) {
        ConcurrentHashMap<String, String> row = usersTable.getRow(username, "username");
        if (row != null) {
            return row.get("email");
        } else {
            return null;
        }
    }




    private static String generateNewPassword() {
        return UUID.randomUUID().toString(); // Replace with actual generated password
    }
    
}
