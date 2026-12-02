package com.rootgui.database.storage;
import java.util.UUID;
public class AuthorityBox {
    // network related information for the authority box will be done at a later stage
    // the authority app still needs to be implemented for this functionality to actually work and be used
    // I'll also need to rework identity handling to integrate with the authority system

    private static String currentAuthorityToken;

    private static String authorityAddress;

    private static String authorityUserName;

    private static String authorityPassword;

    public AuthorityBox(String authorityAddress, String authorityUserName, String authorityPassword) {
        AuthorityBox.authorityAddress = authorityAddress;
        AuthorityBox.authorityUserName = authorityUserName;
        AuthorityBox.authorityPassword = authorityPassword;
    }
    public static String getAuthorityToken() {
        return currentAuthorityToken;
    }


    public static void setAuthorityAddress(String authorityAddress) {
        AuthorityBox.authorityAddress = authorityAddress;
    }

    public static String getAuthorityAddress() {
        return authorityAddress;
    }

    public static boolean validateToken(String token) {
        return currentAuthorityToken != null && currentAuthorityToken.equals(token);
    }

    public static void generateCurrentAuthorityToken() {
        currentAuthorityToken = UUID.randomUUID().toString(); 
    }

    public static String getAuthorityUserName() {
        return authorityUserName;
    }

    public static void setAuthorityPassword(String authorityPassword) {
        AuthorityBox.authorityPassword = authorityPassword;
    }

    public static boolean resetAuthorityPassword(String root, String rootPassword) {
        if (authorityUserName.equals(root) && authorityPassword.equals(rootPassword)) {
            authorityPassword = "";
            return true;
        }
        else {
            System.out.println("Invalid root credentials");
            return false;
        }
       
    }

    public static boolean suspendAuthority(String root, String rootPassword) {
        if (authorityUserName.equals(root) && authorityPassword.equals(rootPassword)) {
            currentAuthorityToken = null;
            return true;
        } else {
            System.out.println("Invalid root credentials");
            return false;
        }
    }


    public static String getAuthorityPassword() {
        return authorityPassword;
    }
}
