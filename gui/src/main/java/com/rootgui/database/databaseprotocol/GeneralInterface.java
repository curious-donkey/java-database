package com.rootgui.database.databaseprotocol;

import com.rootgui.database.socketnetworking.declumpgroup.Payload;
import com.rootgui.database.storage.AuthorityBox;
import com.rootgui.database.storage.UserDataBase;
import com.rootgui.database.storage.UserDataBaseset;
import com.rootgui.database.storage.UserDataSpace;
import com.rootgui.database.storage.Users;

public interface GeneralInterface {

    // GeneralInterface provides static methods for verifying ownership and actions on data spaces, databases, and tables based on a token.
    // consider this the "api" for the actual database storage implementation.

    public static Result verifyDataSpaceOwnershipByToken(String token, String dataSpace) {
        // Implementation for verifying data space ownership by token would go here.
        // This could involve checking if the token is valid and if the user has the necessary permissions for the specified data space.
        UserDataSpace userDataSpace = UserDataBaseset.getUserDataSpace(token);
        return new Result(userDataSpace != null && userDataSpace.getOwner().equals(token));
    }




    public static Result verifyDatabaseOwnershipByToken(String token, String dataSpace, String dataBaseName) {
        // Implementation for verifying rights by token would go here.
        // This could involve checking if the token is valid and if the user has the necessary permissions for the specified action on the database within the data space.

        UserDataSpace userDataSpace = UserDataBaseset.getUserDataSpace(dataSpace);
        UserDataBase userDataBase = userDataSpace.getUserDataBase(dataBaseName);
        String owner = userDataBase.getOwner();
        if (Users.verifyTokenOwnership(token, owner) == true) {
            return new Result(true);
        } else {
            return new Result(false);
        }
    }


    public static Result dataSpaceCommand(String token, String dataSpace, String action, Payload params) {
        // Implementation for verifying data space action would go here.
        // This could involve checking if the token is valid and if the user has the necessary permissions for the data space.
        if (verifyDataSpaceOwnershipByToken(token, dataSpace).getValue() == true) {
            if (action.equals("delete")) {
                UserDataSpace userDataSpace = UserDataBaseset.getUserDataSpace(dataSpace);
                if (userDataSpace != null) {
                    userDataSpace.deleteUserDataBase(params.getPayloadTargetDatabase());
                    return new Result(true);
                }
            }
            if (action.equals("create-database")) {
                UserDataSpace userDataSpace = UserDataBaseset.getUserDataSpace(dataSpace);
                if (userDataSpace != null) {
                    userDataSpace.createUserDataBase(params.getPayloadTargetDatabase(), token);
                    return new Result(true);
                }
            }
            if (action.equals("list-databases")) {
                UserDataSpace userDataSpace = UserDataBaseset.getUserDataSpace(dataSpace);
                if (userDataSpace != null) {
                    Result listResult = userDataSpace.listUserDataBases();
                    return new Result(listResult.getValue());
                }
            }
            
        
        } else {
            
            return new Result(false);
        }
        return new Result(false);
        
    }

    public static Result dataBaseCommand(String token, String dataSpace, String userDataBaseName, String action, Payload params) {
        // Implementation for verifying database action would go here.
        // This could involve checking if the token is valid and if the user has the necessary permissions for the database within the data space.
        
        if (verifyDatabaseOwnershipByToken(token, dataSpace, userDataBaseName).getValue() == true) {
            UserDataSpace userDataSpace = UserDataBaseset.getUserDataSpace(dataSpace);
            if (userDataSpace.dataBaseAction(userDataBaseName, action, params).getValue() == true) {
                return new Result(true);
            } else {
                return new Result(false);
            }
        } else {
            return new Result(false);
        }
    }

    public static Result tableCommand(String token, String dataSpace, String databaseName, String tableName, String action, Payload params) {

        if (verifyDatabaseOwnershipByToken(token, dataSpace, databaseName).getValue() == true) {
            UserDataSpace userDataSpace = UserDataBaseset.getUserDataSpace(dataSpace);
            if (userDataSpace.tableAction(databaseName, tableName, action, params.getPayloadTargetTable()).getValue() == true) {
                return new Result(true);
            } else {
                return new Result(false);
            }
        } else {
            return new Result(false);
        }
    }
    public static Result getCurrentAuthorityToken() {
        return new Result(AuthorityBox.getAuthorityToken());
    }

    public static Result validateAuthorityToken(String token) {
        return new Result(AuthorityBox.validateToken(token));
    }

    public static Result resetTicketAuthoritySession(String authorityUserName, String authorityPassword) {
        // Implementation for setting ticket authority would go here.
        // This could involve updating the authority used for ticket verification.
        if (AuthorityBox.getAuthorityUserName().equals(authorityUserName) && AuthorityBox.getAuthorityPassword().equals(authorityPassword)) {
            AuthorityBox.generateCurrentAuthorityToken();   
            return new Result(AuthorityBox.getAuthorityToken());
        } else {
            System.out.println("Invalid authority credentials");
            return new Result(false);
        }
    }


    public static Result loginUser(String username, String password) {
        String token = Users.generateToken(username, password);
        return new Result(token);
    }

    public static Result logoutUser(String identityKeyValue, String identityType){
        if (identityType.equals("token")) {
            Users.revokeToken(identityKeyValue);
        } else if (identityType.equals("username")) {
            System.out.println("Error: not a token-based identity");
            return new Result(false);
        }
        return new Result(true);
    }

  public static Result validateToken(String token) {
      if (Users.getTokenStatus(token).equals("active")) {
          return new Result(true);
      } else {
          return new Result(false);
      }
  }

  

    
}
