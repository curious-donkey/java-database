package com.rootgui.database.databaseprotocol;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
public class Result {

    private final String type; // Type of the result, e.g., "boolean", "HashMap", etc.
    private boolean truthValue;
    private String message;
    private ConcurrentHashMap<String, String> data;
    private ArrayList<String> listData;
    private String multiRowIndicator;
    private ArrayList<ConcurrentHashMap<String, String>> listDataMap;
    private String resultId = UUID.randomUUID().toString();

    public Result(String type, String message) {
        this.type = type;
        this.message = message;
    }

    public Result(String type, boolean value) {
        this.type = type;
        this.truthValue = value;
    }
    public Result(boolean truthValue) {
        this.type = "boolean";
        this.truthValue = truthValue;
    }
    public Result(String type){
        this.type = type;
    }
    public Result(String type, boolean truthValue, ConcurrentHashMap<String, String> data) {
        this.type = type;
        this.truthValue = truthValue;
        this.data = data;
    }
    
    public Result(String type, boolean truthValue, ArrayList<String> listData) {
        this.type = type;
        this.truthValue = truthValue;
        this.listData = listData;
    }
    public Result(String type, boolean truthValue, String multiRowIndicator, ArrayList<ConcurrentHashMap<String, String>> listDataMap) {
        this.type = type;
        this.truthValue = truthValue;
        this.listDataMap = listDataMap;
        this.multiRowIndicator = multiRowIndicator;
        // multiRowIndicator can be used to differentiate this constructor if needed in the future
    }

    public String getType() {
        return type;
    }

    public boolean getValue() {
        return truthValue;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ConcurrentHashMap<String, String> getData() {
        return data;
    }

    public void setData(ConcurrentHashMap<String, String> data) {
        this.data = data;
    }

    public ArrayList<String> getListData() {
        return listData;
    }
    
    public ArrayList<ConcurrentHashMap<String, String>> getListDataMap() {
        return listDataMap;
    }

    public void setListData(ArrayList<String> listData) {
        this.listData = listData;
    }

    public String packageForSocket() {
        // Implementation for packaging the result for socket transmission would go here.
        // This could involve converting the result into a format suitable for sending over a network socket.
        String packagedResult = "";

        if (null == type) {
            // Example packaging logic based on type
            return "Unknown type";
        }
            else switch (type) {
            case "boolean" -> {
                // Package boolean result
                packagedResult = Boolean.toString(truthValue);
                return packagedResult;
            }
            case "message" -> {
                // Package message result
                packagedResult = message;
                return packagedResult;
            }
            case "HashMap" -> {
                // Package single row data
                for (Map.Entry<String, String> entry : data.entrySet()) {
                    packagedResult = packagedResult.concat(entry.getKey() + "=" + entry.getValue() + ";");
                }
                return packagedResult;
            }
            case "ArrayList" -> {
                // Package multi-row data
                for (ConcurrentHashMap<String, String> row : listDataMap) {
                    for (Map.Entry<String, String> entry : row.entrySet()) {
                        packagedResult = packagedResult.concat(type + entry.getKey() + "=" + entry.getValue() + ";");
                    }
                    packagedResult = packagedResult.concat("|"); // Separate rows
                }
                return packagedResult;
            }
            default -> {
                // Handle unknown type
                return "Unknown type";
            }
        }
        
    }
    public String getResultId() {
        return resultId;
    }

    public String getMultiRowIndicator() {
        return multiRowIndicator;
    }

    
    




}



            






