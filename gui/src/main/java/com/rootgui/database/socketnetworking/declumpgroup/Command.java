package com.rootgui.database.socketnetworking.declumpgroup;
import java.util.HashMap;
public class Command implements ClumpComponent{
    private final String commandString;

    public Command(String commandString) {
        this.commandString = commandString;
    }

    public Command(HashMap<String, String> commandMap) {
        int hashMapSize = commandMap.size();
        String value = "";
        for (int i = 0; i < hashMapSize; i++) {
            String key = Integer.toString(i);
            value = value.concat(commandMap.get(key));
        }
        this.commandString = value;
    }
    

    @Override
    public String getMainValue() {
        return commandString;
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
        return "command";
    }

    @Override
    public String getSecondaryValueType() {
        return "not applicable";
    }

    @Override
    public String getTertiaryValueType() {
        return "not applicable";
    }

    
    public int getSize() {
        return commandString.getBytes().length;
    }
}
