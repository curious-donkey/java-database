package com.rootgui.database.socketnetworking.clumpgroup;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

import com.rootgui.database.socketnetworking.declumpgroup.CompletedClump;

public class SiphonGrouper {

    
    @SuppressWarnings("FieldMayBeFinal")
    private String delimiterCounter = "";
    @SuppressWarnings("FieldMayBeFinal")
    private int delimiterCounterDigit = 0;
    
    private static final String GROUPING_DELIMITER = "exit_1";
        // Delimiter1 used to separate groups within a clump
        // TERMINATION_DELIMITER is used to indicate an emergency close of the socket
        // GROUPING_DELIMITER_2 is used to separate clumps within a clump group
        // There is a start delimiter at the beginning of each clump: "start||||" to prevent issues with parsing and to clearly mark the start of a new clump
            // this is to prevent issues with starting clumps that are bad; I'd implement a type check if I had the time
    private static final String TERMINATION_DELIMITER = "exit_2";
    private static final String GROUPING_DELIMITER_2 = "exit_3";
    private static final String GROUPING_DELIMITER_3 = "start||||";
    private static final int NUMBER_OF_CLUMPS_PER_SEQUENCE = 256;
    private static final int SEQUENCE_NUMBER = 256;
    private static final int COMMAND_SIZE = 512;
    private static final int IDENTITY_SIZE = 4096;
    private static final int PAYLOAD_SIZE = 11264;
    private static final int MAX_CLUMP_SIZE = 16384;
    private static final int MAX_CLUMP_GROUP_SIZE = 131072;
        // max_clump_size times 8 (arbitrary choice for max clump group size)
        // also ensures that the clump group size is a multiple of the clump size for easier memory management
        // also it is set just below the ceiling of available memory for easier allocation
        // the max clump group size is defined by MAX_CLUMP_GROUP_SIZE
        // note that, even though the max clump size and max clump group size are defined, actual clumps and clump groups may be smaller depending on the data being transmitted
    private int clumpsCountedSize = 0;
    private int currentSequenceNumberSize = 0;
    private int currentCommandSize = 0;
    private int currentIdentitySize = 0;
    private int currentPayloadSize = 0;
    private CompletedClump[] clumpArray;
        // There are always five groups in a clump: number of clumps per sequence, sequence number within the clump sequence, command, identity, and payload
        // Group 0: number of clumps per sequence
        // Group 1: sequence number within the clump sequence
        // Group 2: command - contains the command information
        // Group 3: identity - contains the identity information
        // Group 4: payload - contains the relevant payload information; e.g., data or content associated with the command
        
        // addressing/targeting is handled by TCP instead of being included in the clump structure


        // The structure inside the payload group depends on the specific command and may vary accordingly
        // It also means that the payload group may contain nested structures or varying types of data depending on the command
        
        // A clump is a maximum of 16384 bytes, as defined by the protocol


        // if a payload is larger than 16,384 bytes, it needs to be split across multiple clumps

    
    

    @SuppressWarnings("ConvertToTryWithResources")
    public String putClumpsIntoArrayThenCloseSocket(InputStream inputStream) throws IOException {
        HashMap<String, HashMap<String, String>> allGroupsInClump = new HashMap<>();
        HashMap<String, String> currentGroup = new HashMap<>();
        int groupCounter = 0;
        boolean lastSequenceNumberReached = false;
        int clumpsCounted = 0;
        int streamSize = 0;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        boolean isStarted = false;
            // Read all bytes from the input stream
            // This needs to be a seperate thread in order for it to continuously read from the input stream
            // So the below also needs to be executed in a separate thread
            int i = 0;


            while (i == 0) {
                String b = getNextCharacter(dataInputStream);
                if (b.equals("empty")) {
                    System.out.println("No character available, waiting...");
                }
                else if (isStarted == false) {
                    char c = b.charAt(0);
                    String terminationReached = checkCurrentDelimiterCounterDigit(c, GROUPING_DELIMITER_3);

                    if (terminationReached.equals("start")) {
                        System.out.println("Start command received");
                        isStarted = true;
                    }
                    else {
                        System.out.println("Waiting for start command...");
                    }



                }
                else if (isStarted == true) {

                    char c = b.charAt(0);
                    
                    String terminationReached = checkIfCurrentDelimiterCounterDigit(c, GROUPING_DELIMITER, GROUPING_DELIMITER_2, TERMINATION_DELIMITER, delimiterCounterDigit, delimiterCounter);

                    if (terminationReached.equals("group_it")) {
                        System.out.println("Delimiter command received, clumping characters into a group");
                        allGroupsInClump.put("group_" + groupCounter, currentGroup);
                        groupCounter++;
                        if (allGroupsInClump.isEmpty()) {
                            clumpsCountedSize = clumpsCountedSize + b.getBytes().length;
                            if (clumpsCountedSize > NUMBER_OF_CLUMPS_PER_SEQUENCE) {
                                System.out.println("Number of clumps exceeded maximum limit");
                                return "numberOfClumpsExceeded";
                            }
                        }
                        else if (allGroupsInClump.size() == 1) {
                            currentSequenceNumberSize = currentSequenceNumberSize + b.getBytes().length;
                            if (currentSequenceNumberSize > SEQUENCE_NUMBER) {
                                System.out.println("Sequence number exceeded maximum limit");
                                return "sequenceNumberExceeded";
                            }
                            // need to check if last sequence number reached
                            // so I need to implement an inspection of the first two fields while still streaming them in
                        }
                       
                        else if (allGroupsInClump.size() == 2) {
                            currentCommandSize = currentCommandSize + b.getBytes().length;
                            if (currentCommandSize > COMMAND_SIZE) {
                                System.out.println("Command size exceeded maximum limit");
                                return "commandSizeExceeded";
                            }
                        }
                        else if (allGroupsInClump.size() == 3) {
                            currentIdentitySize = currentIdentitySize + b.getBytes().length;
                            if (currentIdentitySize > IDENTITY_SIZE) {
                                System.out.println("Identity size exceeded maximum limit");
                                return "identitySizeExceeded";
                            }
                        }
                        else if (allGroupsInClump.size() == 4) {
                            currentPayloadSize = currentPayloadSize + b.getBytes().length;
                            if (currentPayloadSize > PAYLOAD_SIZE) {
                                System.out.println("Payload size exceeded maximum limit");
                                return "payloadSizeExceeded";
                            }
                            
                        }
                        else {
                            System.out.println("Unexpected group count: " + allGroupsInClump.size());
                            return "unexpectedGroupCount"; // exit the loop if unexpected group count occurs
                        }
                        
                        // space for any additional processing before clearing the current group
                        
                        if (groupCounter == 0 && streamSize == 0) {
                            streamSize = readStreamValue(currentGroup);
                            clumpArray = new CompletedClump[streamSize - 1];
                        }
                        if (groupCounter == 1) {
                            clumpsCounted = readStreamValue(currentGroup);
                            if (clumpsCounted == streamSize) {
                                System.out.println("All clumps counted for the current stream");
                                lastSequenceNumberReached = true;
                            }
                        }
                        currentGroup.clear();
                        
                        


                    }
                    else if (terminationReached.equals("last_group_in_clump")){
                        if(allGroupsInClump.size() != 3){
                            System.out.println("Unexpected group count: " + allGroupsInClump);
                            currentGroup.clear();
                        }else{
                        allGroupsInClump.put("group_" + groupCounter, currentGroup);
                        groupCounter = 0;
                        currentGroup.clear();
                        currentCommandSize = 0;
                        currentIdentitySize = 0;
                        currentPayloadSize = 0;
                        clumpArray[clumpsCounted - 1] = formClump(allGroupsInClump);
                    }
                    }
                    else if (lastSequenceNumberReached == true) {
                        System.out.println("Termination delimiter received, ending read");
                        break;
                    }
                    else if (terminationReached.equals("closeSocket")) {
                        System.out.println("Close socket command received, ending read");
                        return "closeSocket";
                    }

                    else {
                        System.out.println("Character is part of current group: " + c);
                        currentGroup.put("" + currentGroup.size(), Character.toString(c));
                    }
                }
            
            }
            return "success";
        
    }

    

    protected String checkIfCurrentDelimiterCounterDigit(char inputCharacter, String delimiter, String delimiter2, String terminationDelimiter, int delimiterCounterDigit, String delimiterCounter) {

        char checkedCharacter = delimiter.charAt(delimiterCounterDigit);
        
        if (Character.toString(inputCharacter).equals(Character.toString(checkedCharacter))) {
            delimiterCounterDigit++;
            delimiterCounter = delimiterCounter.concat(Character.toString(inputCharacter));
            
            if (delimiterCounter.equals(delimiter)) {
                System.out.println("Received termination command");
                return "group_it";
                }
            if (delimiterCounter.equals(terminationDelimiter)) {
                System.out.println("Received termination command");
                return "closeSocket";
            }
            if (delimiterCounter.equals(delimiter2)) {
                System.out.println("Received last group in clump command");
                return "last_group_in_clump";
            }
            if(delimiterCounter.equals("start||||")) {
                System.out.println("Received start command");
                return "start";
            }
            else {
                return "false";
            }

            } 
        else {
            
            this.delimiterCounterDigit = 0;
            this.delimiterCounter = "";
            return "false";
            }
    }

    public String checkCurrentDelimiterCounterDigit(char inputCharacter, String delimiter) {
        char checkedCharacter = delimiter.charAt(delimiterCounterDigit);
        if (Character.toString(inputCharacter).equals(Character.toString(checkedCharacter))) {
            this.delimiterCounterDigit++;
            this.delimiterCounter = this.delimiterCounter.concat(Character.toString(inputCharacter));
            if(this.delimiterCounter.equals(GROUPING_DELIMITER_3)) {
                System.out.println("Received start command");
                return "start";
            }else {
                return "false";
            }
        }else {
            this.delimiterCounterDigit = 0;
            this.delimiterCounter = "";
            return "false";
        }
        
    }

    protected String getNextCharacter(DataInputStream inputStream) throws IOException {
        return inputStream.readUTF();
}


    

    


    protected CompletedClump formClump(HashMap<String, HashMap<String, String>> allGroupsInClump) {
        return new CompletedClump(allGroupsInClump);
    }

    private int readStreamValue(HashMap<String, String> currentGroup) {
        
        int streamSize = currentGroup.size();
        int counter = 0;
        String value = "";
        while (counter < streamSize) {
            value = value.concat(currentGroup.get(Integer.toString(counter)));
            counter++;
        }

        return Integer.parseInt(value);
    }

    public CompletedClump[] getClumpArray() {
        return clumpArray;
    }


    
    public static int getMaxClumpSize() {
        return MAX_CLUMP_SIZE;
    }


}







