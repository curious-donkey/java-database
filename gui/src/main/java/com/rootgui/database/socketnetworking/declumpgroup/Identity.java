package com.rootgui.database.socketnetworking.declumpgroup;

import java.util.HashMap;

public class Identity implements ClumpComponent {

    private String username;
    private String password;
    private String sessionToken;
    private String authorityToken;
        // stub field for now
        // I need to design the authority token handling mechanism
        // and I need to make the authoritzation app first


    public Identity(String username, String password) {
        this.username = username;
        this.password = password;
        
    }
    
    public Identity(HashMap<String, String> identityMap) {
        int hashMapSize = identityMap.size();
        String value = "";
        for (int i = 0; i < hashMapSize; i++) {
            String key = Integer.toString(i);
            value = value.concat(identityMap.get(key));
        }
        this.username = value.split(",")[0];
        this.password = value.split(",")[1];
        if (value.split(",").length == 3) {
            this.sessionToken = value.split(",")[2];
        }

    }

    public Identity(String sessionToken) {
        this.sessionToken = sessionToken;
    }

    @Override
    public String getMainValue() {
        return username;
    }

    @Override
    public String getSecondaryValue() {
        return password;
    }

    @Override
    public String getTertiaryValue() {
        return sessionToken;
    }

    @Override
    public String getMainValueType() {
        return "username";
    }

    @Override
    public String getSecondaryValueType() {
        return "password";
    }

    @Override
    public String getTertiaryValueType() {
        return "sessionToken";
    }

    int getSize() {
        return (username.getBytes().length + password.getBytes().length + (sessionToken != null ? sessionToken.getBytes().length : 0));
    }

    public String getStringValue() {
        if (sessionToken == null) {
            return username + "," + password;
        } else {
            return sessionToken;
        }
    }
    
    
    




}
