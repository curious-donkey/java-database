/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.rootgui.database.socketnetworking.declumpgroup;

import java.util.HashMap;


public class LinkNumber implements ClumpComponent{
    private final int sequenceNumber;

    public LinkNumber(HashMap<String, String> group1) {
        int hashMapSize = group1.size();
        String value = "";
        for (int i = 0; i < hashMapSize; i++) {
            String key = Integer.toString(i);
            value = value.concat(group1.get(key));
        }
        this.sequenceNumber = Integer.parseInt(value);
    }

    public LinkNumber() {
        this.sequenceNumber = 0;
    }

    public LinkNumber(int sequenceNumber2) {
        this.sequenceNumber = sequenceNumber2;
    }

    public int getSequenceNumber() {
        return sequenceNumber;
    }

    @Override
    public String getMainValue() {
        return Integer.toString(sequenceNumber);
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
        return "sequenceNumber";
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
        return Integer.toString(sequenceNumber).getBytes().length;
    }
}
