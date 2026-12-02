package com.rootgui.database.databaseprotocol;

import com.rootgui.database.socketnetworking.declumpgroup.ClumpStream;
import com.rootgui.database.socketnetworking.declumpgroup.Command;
import com.rootgui.database.socketnetworking.declumpgroup.CompletedClump;
import com.rootgui.database.socketnetworking.declumpgroup.Identity;
import com.rootgui.database.socketnetworking.declumpgroup.Payload;

public class DatabaseInteractor {

    private final CompletedClump[] clumps;
    private Result result;
    private Identity identity;
    private Command command;
    private Payload payload;
    private CompletedClump clump;

    public DatabaseInteractor(CompletedClump[] clumps) {
        this.clumps = clumps;
    }

    // although all three groups are able to be any size, in practice for now the commands are to be one word each
    // the identity group is expected to contain identifying information about the sender - which reduces it down to three fields for now: "username", "password", and "session-token" 
        // it is to have no mandatory external dependencies
    // the payload group is expected to contain the data being sent: for this project in practice the payload will be in csv columns that are seperated into rows by semicolons
    // it can still be of any size within those bounds though; within practical performance limits of course

    public CompletedClump processCommand() {

      ClumpStream stream = new ClumpStream(clumps);

      this.result = identifyThenDoCommand(stream.getCommand(), stream.getIdentity(), stream.getPayload());
      this.command = new Command(stream.getCommand());
      this.identity = new Identity(stream.getIdentity());
    

      Payload payload = new Payload(result.packageForSocket());

      this.clump = new CompletedClump(this.command, this.identity, payload);

      
      return this.clump;
    }

    private Result identifyThenDoCommand(String command, String identity, String payload) {
        // Implement command handling logic here based on command, identity, and payload

         if (identity == null || identity.isEmpty()) {
             return new Result(false); // Identity is required
         }
         if (command == null || command.isEmpty()) {
             return new Result(false); // Command is required
         }
         if (payload == null || payload.isEmpty()) {
             return new Result(false); // Payload is required
         }
         else {
             return doCommand(command, identity, payload); // Return true if command processed successfully, false otherwise
         }
        
    }
    
    private Identity parseIdentity(String identity) {
        this.identity = new Identity(identity);
        // Implement identity parsing logic here
        return this.identity;
    }



    private Result doCommand(String command, String identity, String payload) {     
      if (command.equals("login")) {
          // Implement login logic here
          Identity parsedIdentity = parseIdentity(identity); 
          return GeneralInterface.loginUser(parsedIdentity.getMainValue(), parsedIdentity.getSecondaryValue());
      }
      if (command.equals("logout")) {
          // Implement logout logic here 
          Identity parsedIdentity = parseIdentity(identity);
          return GeneralInterface.logoutUser(parsedIdentity.getMainValue(), parsedIdentity.getSecondaryValue());
      }
      if (command.equals("get-row")){
          // Implement database action logic here
          Identity parsedIdentity = parseIdentity(identity);
          // need to parse the payload to produce the parameters for the database action
          Payload parsedPayload = new Payload(payload).splitOffTargetDataBase();  
          return GeneralInterface.tableCommand(parsedIdentity.getTertiaryValue(), parsedIdentity.getMainValue(), parsedPayload.getPayloadTargetDatabase(), parsedPayload.getPayloadTargetTable(), command,parsedPayload);
      }
      if (command.equals("update-data")){
          // Implement database action logic here
          Identity parsedIdentity = parseIdentity(identity);
          Payload parsedPayload = new Payload(payload).splitOffTargetDataBase();
          return GeneralInterface.tableCommand(parsedIdentity.getTertiaryValue(), parsedIdentity.getMainValue(), parsedPayload.getPayloadTargetDatabase(), parsedPayload.getPayloadTargetTable(), command, parsedPayload);
          
      }
      if (command.equals("delete-row")){
          // Implement database action logic here
          Identity parsedIdentity = parseIdentity(identity);
          Payload parsedPayload = new Payload(payload).splitOffTargetDataBase();
          return GeneralInterface.tableCommand(parsedIdentity.getTertiaryValue(), parsedIdentity.getMainValue(), parsedPayload.getPayloadTargetDatabase(), parsedPayload.getPayloadTargetTable(), command, parsedPayload);
      }
      if (command.equals("insert-data")){
          // Implement database action logic here
          Identity parsedIdentity = parseIdentity(identity);
          Payload parsedPayload = new Payload(payload).splitOffTargetDataBase();
          return GeneralInterface.tableCommand(parsedIdentity.getTertiaryValue(), parsedIdentity.getMainValue(), parsedPayload.getPayloadTargetDatabase(), parsedPayload.getPayloadTargetTable(), command, parsedPayload);
      }
      if (command.equals("get-multiple-rows")) {
          // Implement database action logic here
          Identity parsedIdentity = parseIdentity(identity);
          Payload parsedPayload = new Payload(payload).splitOffTargetDataBase();
          return GeneralInterface.tableCommand(parsedIdentity.getTertiaryValue(), parsedIdentity.getMainValue(), parsedPayload.getPayloadTargetDatabase(), parsedPayload.getPayloadTargetTable(), command, parsedPayload);
      }
      
      if (command.equals("create-table")) {
          // Implement database action logic here
          Identity parsedIdentity = parseIdentity(identity);
          Payload parsedPayload = new Payload(payload).splitOffTargetDataBase();
          return GeneralInterface.dataBaseCommand(parsedIdentity.getTertiaryValue(), parsedIdentity.getMainValue(), parsedPayload.getPayloadTargetDatabase(), command, parsedPayload);
      }
      if (command.equals("delete-table")) {
          // Implement database action logic here
          Identity parsedIdentity = parseIdentity(identity);
          Payload parsedPayload = new Payload(payload).splitOffTargetDataBase();
          return GeneralInterface.dataBaseCommand(parsedIdentity.getTertiaryValue(), parsedIdentity.getMainValue(), parsedPayload.getPayloadTargetDatabase(), command, parsedPayload);
      }
      if (command.equals("list-tables")) {
          // Implement database action logic here
          Identity parsedIdentity = parseIdentity(identity);
          Payload parsedPayload = new Payload(payload).splitOffTargetDataBase();
          return GeneralInterface.dataBaseCommand(parsedIdentity.getTertiaryValue(), parsedIdentity.getMainValue(), parsedPayload.getPayloadTargetDatabase(), command, parsedPayload);
      }
      
      
      if (command.equals("delete-database")) {
          // Implement database action logic here
          Identity parsedIdentity = parseIdentity(identity);
          Payload parsedPayload = new Payload(payload).splitOffTargetDataBase();
          return GeneralInterface.dataBaseCommand(parsedIdentity.getTertiaryValue(), parsedIdentity.getMainValue(), parsedPayload.getPayloadTargetDatabase(), command, parsedPayload);
      }
      if (command.equals("create-database")) {
          // Implement database action logic here
          Identity parsedIdentity = parseIdentity(identity);
          Payload parsedPayload = new Payload(payload).splitOffTargetDataBase();
          return GeneralInterface.dataBaseCommand(parsedIdentity.getTertiaryValue(), parsedIdentity.getMainValue(), parsedPayload.getPayloadTargetDatabase(), command, parsedPayload);
      }
      if (command.equals("list-databases")) {
          // Implement database action logic here
          Identity parsedIdentity = parseIdentity(identity);
          Payload parsedPayload = new Payload(payload).splitOffTargetDataBase();
          return GeneralInterface.dataBaseCommand(parsedIdentity.getTertiaryValue(), parsedIdentity.getMainValue(), parsedPayload.getPayloadTargetDatabase(), command, parsedPayload);
      }
      else {
          return new Result(false); // Unknown command
        }
    }

   
    public Result getResult() {
        return this.result;
    }
    public Identity getIdentity() {
        return this.identity;
    }

}
