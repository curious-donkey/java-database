package com.rootgui.database.storage;
import java.util.concurrent.ConcurrentHashMap;
public class UserDataBaseset {


    private static final ConcurrentHashMap<String, UserDataSpace> userDataMap;

    static {
        userDataMap = new ConcurrentHashMap<>();
    }

    
    public static boolean addUserDataSpace(String userId, UserDataSpace dataSpace) {
        if (userDataMap.containsKey(userId)) {
            return false;
        }else {
            userDataMap.put(userId, dataSpace);
            return true;
        }
    }
    
    public static boolean removeUserDataSpace(String userId, String root, String rootPassword) {
        // needs to check for root and rootPassword before removing the user data space
        // removing a user requires root privileges

        if (MainDataBase.authenticateRootUser(root, rootPassword) == false) {
            return false;
        }else {

        
        if (userDataMap.containsKey(userId)) {
            userDataMap.remove(userId);
            return true;
        } else {
            return false;
            }
        }
    }


    public static UserDataSpace getUserDataSpace(String userId) {
        return userDataMap.get(userId);
    }

    
}
