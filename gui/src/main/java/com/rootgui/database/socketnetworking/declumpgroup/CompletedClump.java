package com.rootgui.database.socketnetworking.declumpgroup;

import java.util.HashMap;

public class CompletedClump {

    // this is for sending across the network as a completed clump containing command, identity, and payload
    // a clump is a maximum of 16384 bytes
        // a command is a maximum of 1024 bytes
        // an identity is a maximum of 4096 bytes
        // a payload is a maximum of 11264 bytes
        
    private final ChainSize chainSize;
    private final LinkNumber sequenceNumber;

    private final Command command;
    private final Identity identity;
    private final Payload payload;
    
    


   

   
    public CompletedClump(HashMap<String, HashMap<String, String>> allGroupsInClump) {
        // Group 0: number of clumps per sequence
        // Group 1: sequence number within the clump sequence
        // Group 2: command
        // Group 3: identity
        // Group 4: payload
        this.chainSize = new ChainSize(allGroupsInClump.get("group_0"));
        this.sequenceNumber = new LinkNumber(allGroupsInClump.get("group_1"));
        this.command = new Command(allGroupsInClump.get("group_2"));
        this.identity = new Identity(allGroupsInClump.get("group_3"));
        this.payload = new Payload(allGroupsInClump.get("group_4"));
        
    }

    public CompletedClump(Command command, Identity identity, Payload payload) {
        this.chainSize = new ChainSize();
        this.sequenceNumber = new LinkNumber();
        this.command = command;
        this.identity = identity;
        this.payload = payload;
    }



    public CompletedClump(int clumpsNeeded, int currentSequenceNumber, String commandDataChunk, String identityDataChunk, String payloadDataChunk) {
        this.chainSize = new ChainSize(clumpsNeeded);
        this.sequenceNumber = new LinkNumber(currentSequenceNumber);
        this.command = new Command(commandDataChunk);
        this.identity = new Identity(identityDataChunk);
        this.payload = new Payload(payloadDataChunk);
    }
    




    public ChainSize getChainSize() {
        return chainSize;
    }

    public LinkNumber getLinkNumber() {
        return sequenceNumber;
    }

    public Command getCommand() {
        return command;
    }

    public Identity getIdentity() {
        return identity;
    }

    public Payload getPayload() {
        return payload;
    }

    public int getCommandSize() {
        return command.getSize();
    }

    public int getIdentitySize() {
        return identity.getSize();
    }

    public int getPayloadSize() {
        return payload.getSize();
    }

    public int getNumberOfClumps() {
        return chainSize.getNumberOfClumps();
    }

    public int getSequenceNumber() {
        return sequenceNumber.getSequenceNumber();
    }

    public void encapsulate() {
        // encapsulate the command, identity, and payload into a single clump string for network transmission

    }

    public int sizeString() {
        String clumpString = "";
        String commandString = command.getMainValue();
        String identityString = identity.getStringValue();
        String payloadString = payload.getMainValue();
        clumpString = commandString + "exit_1" + identityString + "exit_1" + payloadString + "exit_3";
        return clumpString.length();
    }

    public String setToString() {
        String commandString = command.getMainValue();
        String identityString = identity.getStringValue();
        String payloadString = payload.getMainValue();
        if (chainSize != null && sequenceNumber != null) {
            return "start||||" + chainSize.getNumberOfClumps() + "exit_0" + sequenceNumber.getSequenceNumber() + "exit_0" + commandString + "exit_1" + identityString + "exit_1" + payloadString + "exit_3";
        }
        else {
            return "start||||" +  "1" + "exit_1" + "1" + "exit_1" + commandString + "exit_1" + identityString + "exit_1" + payloadString + "exit_3";
        }
        
    }

    


}
