package com.rootgui.database.socketnetworking.declumpgroup;

public class ClumpStream {



    private final CompletedClump[] clumps;
    
    private String command = "";
    private String identity = "";
    private String payload = "";



    public ClumpStream(CompletedClump[] clump) {
        this.clumps = clump;
        consolidateClumps();
    }
  
    private boolean consolidateClumps() {
        int expectedSequenceNumber = 0;

        for (CompletedClump clump : clumps) {
            if (clump.getSequenceNumber() != expectedSequenceNumber) {
                System.err.println("Warning: Clumps out of order. Expected sequence number " + expectedSequenceNumber + " but got " + clump.getSequenceNumber());
                return false;
            }
            command += clump.getCommand().toString();
            identity += clump.getIdentity().toString();
            payload += clump.getPayload().toString();
            expectedSequenceNumber++;
        }        
        return true;
    }

    public String getCommand() {
        return command;
    }

    public String getIdentity() {
        return identity;
    }

    public String getPayload() {
        return payload;
    }
}