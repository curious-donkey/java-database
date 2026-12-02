/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.rootgui.database.socketnetworking.declumpgroup;

import java.util.HashMap;


public class ChainSize implements ClumpComponent{

    private final int numberOfClumps;

    public ChainSize(HashMap<String, String> group0) {
        int hashMapSize = group0.size();
        String value = "";
        for (int i = 0; i < hashMapSize; i++) {
            String key = Integer.toString(i);
            value = value.concat(group0.get(key));
        }
        this.numberOfClumps = Integer.parseInt(value);
    }

    


    public ChainSize() {
        this.numberOfClumps = 0;
    }

    public ChainSize(int numberOfClumps2) {
        this.numberOfClumps = numberOfClumps2;
    }




    public int getNumberOfClumps() {
        return numberOfClumps;
    }

    @Override
    public String getMainValue() {
        return Integer.toString(numberOfClumps);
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
        return "numberOfClumps";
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
        return Integer.toString(numberOfClumps).getBytes().length;
    }
}