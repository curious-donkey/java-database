package com.rootgui.database.storage;
import java.util.concurrent.ConcurrentHashMap;

import com.rootgui.database.databaseprotocol.Result;
import com.rootgui.database.socketnetworking.declumpgroup.Payload;
public class UserDataSpace {


private final String dataSpaceName;
private final String owner;
private final ConcurrentHashMap<String, UserDataBase> userDataBases;

public UserDataSpace(String dataSpaceName, String owner) {
    this.dataSpaceName = dataSpaceName;
    this.owner = owner;
    this.userDataBases = new ConcurrentHashMap<>();
}


public Result createUserDataBase(String dataBaseName, String owner) {
    if (userDataBases.containsKey(dataBaseName)) {
        return new Result("boolean", false); // Database already exists
    }
    userDataBases.put(dataBaseName, new UserDataBase(dataBaseName, owner));
    return new Result("boolean", true);
}

    
public UserDataBase getUserDataBase(String dataBaseName) {
    return userDataBases.get(dataBaseName);
}


public Result deleteUserDataBase(String dataBaseName) {
    if (!userDataBases.containsKey(dataBaseName)) {
        return new Result("boolean", false); // Database does not exist
    }
    userDataBases.remove(dataBaseName);
    return new Result("boolean", true);
}


public Result listUserDataBases() {
    String sb = "";
    for (String dataBaseName : userDataBases.keySet()) {
        System.out.println(dataBaseName);
        sb += dataBaseName + ", ";
    }
    if (sb.endsWith(", ")) {
        sb = sb.substring(0, sb.length() - 2);
    }
    return new Result("string", sb);
}

public Result dataBaseAction(String dataBaseName, String action, Payload params) {
    UserDataBase userDataBase = userDataBases.get(dataBaseName);
    if (userDataBase == null) {
        System.out.println("Database does not exist");
        return new Result("boolean", false);
    }
    else {

        String tableName = params.getPayloadTargetTable();
        
        String dataParam = params.getPayloadForDataStructures();
        
        userDataBase.tableAction(tableName, action, dataParam);
        return new Result("boolean", true); // Assuming action was successful




    }
}


public Result getOwner() {
    return new Result("string", owner);
}

public Result getDataSpaceName() {
    return new Result("string", dataSpaceName);
}

public Result tableAction(String databaseName, String tableName, String action, String params) {
    // this method is intended to perform actions on a table within a specific database in the data space.
    // The actual implementation would depend on the actions supported by the UserDataBase class.
    UserDataBase userDataBase = userDataBases.get(databaseName);
    if (userDataBase == null) {
        return new Result("boolean", false);
        }
    else {

        
        return userDataBase.tableAction(tableName, action, params); // Assuming action was successful
        
        }
    }


}
