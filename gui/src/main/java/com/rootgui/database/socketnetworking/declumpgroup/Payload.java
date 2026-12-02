package com.rootgui.database.socketnetworking.declumpgroup;

import java.util.HashMap;

public class Payload implements ClumpComponent {

    private final String payloadLoad; 
    private String payloadTargetDatabase;
    private String payloadTargetTable;
    private String payloadForDataStructures;

    public Payload(String payloadLoad) {
        this.payloadLoad = payloadLoad;
        this.payloadTargetDatabase = "";
    }

    public Payload(HashMap<String, String> payloadMap) {
        int hashMapSize = payloadMap.size();
        String value = "";
        for (int i = 0; i < hashMapSize; i++) {
            String key = Integer.toString(i);
            value = value.concat(payloadMap.get(key));
        }
        this.payloadLoad = value;
        this.payloadTargetDatabase = "";
    }

    
    public String getPayloadForDataStructures() {
        return payloadForDataStructures;
    }


    
    @Override
    public String getMainValue() {
        return payloadLoad;
    }

    @Override
    public String getSecondaryValue() {
        return "not applicable";
    }

    @Override
    public String getTertiaryValue() {
        return "not applicable";
    }
    @Override
    public String getMainValueType() {
        return "payload";
    }

    @Override
    public String getSecondaryValueType() {
        return "not applicable";
    }

    @Override
    public String getTertiaryValueType() {
        return "not applicable";
    }

    int getSize() {
        return payloadLoad.getBytes().length;
    }


    public Payload splitOffTargetDataBase() {
        
        String[] parts = this.payloadLoad.split("\\|");
        this.payloadTargetDatabase = parts[0];
        this.payloadTargetTable = parts[1];
        this.payloadForDataStructures = parts[2];
        return this;
    }

    public String getPayloadTargetDatabase() {
        return payloadTargetDatabase;
    }

    public String getPayloadTargetTable() {
        return payloadTargetTable;
    }




}
