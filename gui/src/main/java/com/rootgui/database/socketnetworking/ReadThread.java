package com.rootgui.database.socketnetworking;

import java.io.IOException;
import java.io.InputStream;

import com.rootgui.database.databaseprotocol.DatabaseInteractor;
import com.rootgui.database.socketnetworking.clumpgroup.SiphonGrouper;
import com.rootgui.database.socketnetworking.declumpgroup.CompletedClump;

public class ReadThread extends Thread {
    private CompletedClump result;

    private final InputStream inputStream;

 

    public ReadThread(InputStream inputStream) {
        this.inputStream = inputStream;
    }


    @Override
    public void run() {

        try {
            SiphonGrouper grouper = new SiphonGrouper();
            String readStatus = grouper.putClumpsIntoArrayThenCloseSocket(inputStream);
            if (!readStatus.equals("success")) {
                System.out.println("Read status: " + readStatus);
            }else{
            CompletedClump[] clumps = grouper.getClumpArray();
            DatabaseInteractor databaseInteractor = new DatabaseInteractor(clumps);
            result = databaseInteractor.processCommand();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public CompletedClump getResult() {
        return result;
    }
    
}
