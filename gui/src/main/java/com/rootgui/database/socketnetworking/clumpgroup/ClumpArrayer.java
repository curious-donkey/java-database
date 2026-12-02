package com.rootgui.database.socketnetworking.clumpgroup;

import java.util.ArrayList;

import com.rootgui.database.socketnetworking.declumpgroup.Command;
import com.rootgui.database.socketnetworking.declumpgroup.CompletedClump;
import com.rootgui.database.socketnetworking.declumpgroup.Identity;
import com.rootgui.database.socketnetworking.declumpgroup.Payload;

public class ClumpArrayer {



    private final CompletedClump result;
    private final int size;

    public ClumpArrayer(CompletedClump clump, int size) {
        this.result = clump;
        this.size = size;
    }   


    public ArrayList<CompletedClump> getClumps() {System.out.println("Clump size exceeds maximum allowed size");
                int clumpsNeeded = this.size / (SiphonGrouper.getMaxClumpSize() * 5);
                System.out.println("Clumps needed: " + clumpsNeeded);
                ArrayList<CompletedClump> clumps = new ArrayList<>();
                Command command = result.getCommand();
                Identity identity = result.getIdentity();
                Payload payload = result.getPayload();

                String commandData = command.getMainValue();
                String identityData = identity.getStringValue();
                String payloadData = payload.getMainValue();


                int commandDataChunkSize = commandData.getBytes().length / clumpsNeeded;
                int identityDataChunkSize = identityData.getBytes().length / clumpsNeeded;
                int payloadDataChunkSize = payloadData.getBytes().length / clumpsNeeded;

                int commandDataIndex = 0;
                int identityDataIndex = 0;
                int payloadDataIndex = 0;
                int currentSequenceNumber = 0;
                

                while (commandDataIndex < commandData.getBytes().length || identityDataIndex < identityData.getBytes().length || payloadDataIndex < payloadData.getBytes().length) {
                    String commandDataChunk = commandData.substring(commandDataIndex, commandDataIndex + commandDataChunkSize);
                    String identityDataChunk = identityData.substring(identityDataIndex, identityDataIndex + identityDataChunkSize);
                    String payloadDataChunk = payloadData.substring(payloadDataIndex, payloadDataIndex + payloadDataChunkSize);
                    

                    commandDataIndex += commandDataChunkSize;
                    identityDataIndex += identityDataChunkSize;
                    payloadDataIndex += payloadDataChunkSize;
                    CompletedClump clump = new CompletedClump(clumpsNeeded, currentSequenceNumber, commandDataChunk, identityDataChunk, payloadDataChunk);
                    currentSequenceNumber++;
                    
                    clumps.add(clump);


                }

                return clumps;
    }
}
