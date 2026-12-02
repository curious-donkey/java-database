package com.rootgui.database.socketnetworking;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;

import com.rootgui.database.socketnetworking.clumpgroup.ClumpArrayer;
import com.rootgui.database.socketnetworking.clumpgroup.SiphonGrouper;
import com.rootgui.database.socketnetworking.declumpgroup.CompletedClump;
/**
 * WriteThread
 */
public class WriteThread extends Thread {
    private final OutputStream outputStream;
    private ArrayList<CompletedClump> clumps;
    private final ReadThread readThread;
    

    public WriteThread(OutputStream outputStream, ReadThread readThread) {
        this.readThread = readThread;
        this.outputStream = outputStream;
        this.clumps = null;
    }

    private boolean determineOutput() {
        CompletedClump result = readThread.getResult();
        int size = result.sizeString();

        if (size > SiphonGrouper.getMaxClumpSize()) {
                ClumpArrayer clumpArrayer = new ClumpArrayer(result, size);
                this.clumps = clumpArrayer.getClumps();
                
            return true;
            } else {
                System.out.println("Single clump size: " + size);
                return false;
            }

        }



    @Override
    public void run() {
        try {
            if (determineOutput() == true) {
                for (CompletedClump clump : clumps) {
                    String clumpString = clump.setToString();
                    outputStream.write(clumpString.getBytes());
                    outputStream.flush();
                }
            } else if (determineOutput() == false) {
                CompletedClump result = readThread.getResult();
                String resultString = result.setToString();
                outputStream.write(resultString.getBytes());
                outputStream.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
