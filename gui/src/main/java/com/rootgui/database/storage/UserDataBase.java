package com.rootgui.database.storage;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

import com.rootgui.database.databaseprotocol.Result;
public class UserDataBase {
    
    private final String dataBaseName;
    private final String owner;
    private final ConcurrentHashMap<String, Table> tables;
    
    
    UserDataBase(String dataBaseName, String owner) {
        this.dataBaseName = dataBaseName;
        this.owner = owner;
        this.tables = new ConcurrentHashMap<>();
    }
    public String getDataBaseName() {
        return dataBaseName;
    }

    public String getOwner() {
        return owner;
    }

    public ConcurrentHashMap<String, Table> getTables() {
        return tables;
    }

    public Table getTable(String tableName) {
        return tables.get(tableName);
    }

    private Result addTable(String tableName, Table table) {
        if (tables.containsKey(tableName)) {
            return new Result("boolean", false); // Table already exists
        }
        tables.put(tableName, table);
        return new Result("boolean", true);
    }

    private Result removeTable(String tableName) {
        if (!tables.containsKey(tableName)) {
            return new Result("boolean", false); // Table does not exist
        }
        tables.remove(tableName);
        return new Result("boolean", true);
    }



    public Result tableAction(String tableName, String action, String params) {
        Table table = tables.get(tableName);
        if (table == null) {
            return new Result("boolean", false); // Table does not exist
        }
        else if (action.equals("delete-table")) {
            return removeTable(tableName);
        }
        else if (action.equals("create-table")) {
            if (params == null) {
                return new Result("boolean", false);
            }
            else {
               ArrayList<String> columnHeaders = new ArrayList<>();
               ArrayList<String> primaryKeyColumns = new ArrayList<>();
               String[] columnArray = params.split(",");
               for (String column : columnArray) {
                   columnHeaders.add(column.trim());
               }
               // Assuming the first two columns are primary key columns
               // Assumes that if for creating a table, there will be a csv string of column names provided in params


               primaryKeyColumns.add(columnArray[0].trim()); // Assuming the first column is the primary key column
               primaryKeyColumns.add(columnArray[1].trim()); // Adding the first column as primary key column


                Table newTable = new Table(tableName, columnHeaders, primaryKeyColumns); // Assuming Table has a constructor that takes the table name and a map of values
                return addTable(tableName, newTable);
            }
            
        }
        else if (action.equals("insert-data")) {

            if (params == null) {
                return new Result("boolean", false); // Parameters not provided
            }
            else {
                String[] rows = params.split(";"); // Assuming each row is separated by a semicolon
                for (String row : rows) {
                    String[] cells = row.split(","); // assumes each cell in a row is separated by a comma
                    ConcurrentHashMap<String, String> rowData = new ConcurrentHashMap<>();
                    for (String cell : cells) {
                        String[] splitCell = cell.split("=");
                        if (splitCell.length == 2) {
                            rowData.put(splitCell[0].trim(), splitCell[1].trim());
                        }
                    }
                    table.addRow(rowData); 
                    removeTable(tableName); // updating the table by removing and re-adding it
                    addTable(tableName, table); // Re-adding the table after inserting data
                }
            }


            return new Result("boolean", true);
        }

        else if (action.equals("get-row")) {
            if (params == null) {
                return new Result("boolean", false); // Row identifier not provided
            }else {
                String[] rowValues = params.split(","); // Assuming row values are provided as comma-separated string
                if (rowValues.length < 2) {
                    return new Result("boolean", false); // Not enough parameters provided
                }else {
                    String rowName = rowValues[0].trim(); // Assuming the first value is the row identifier
                    String rowValue = rowValues[1].trim();
                    ConcurrentHashMap<String, String> tableData = table.getRow(rowValue, rowName); 
                    if (tableData == null) {
                        return new Result("boolean", false); // Row not found
                    }
                    else {
                        return new Result("HashMap", true, tableData); // Row found, returning the data
                    }
                }
            }
            
        }
        else if (action.equals("get-multiple-rows")){

            
            if (params == null) {
                return new Result("boolean", false); // Row identifier not provided
            }else {
                String[] rowValues = params.split(","); // Assuming row values are provided as comma-separated string
                if (rowValues.length < 2) {
                    return new Result("boolean", false); // Not enough parameters provided
                }else {
                    String keyValue = rowValues[0].trim(); // Assuming the first value is the row identifier
                    String rowValue = rowValues[1].trim();
                    ArrayList<ConcurrentHashMap<String, String>> tableData = table.getMultipleRows(rowValue, keyValue); 
                    if (tableData == null || tableData.isEmpty()) {
                        return new Result("boolean", false); // Row not found
                    }
                    else {
                        return new Result("ArrayList", true, "multi-row", tableData); // Row found, returning the data
                    }
                }
            }
            
        }


    


        

        else if (action.equals("list-tables")) {
            ArrayList<String> tableNames = listTables(); // Assuming there is a method to list all table names
            return new Result("ArrayList", true, tableNames); // Assuming Result has a constructor that takes a success flag and a data object
        }
        else if (action.equals("update-data")) { 
            String[] keyParams = params.split("|\\|", 2); // Assuming the first part contains primary key info
            String primaryKeyPair = keyParams[0].trim();
            String[] primaryKeyParts = primaryKeyPair.split("=");
            if (primaryKeyParts.length != 2) {
                return new Result("boolean", false); // Invalid primary key format
            }else {
                String primaryKeyColumn = primaryKeyParts[0].trim();
                String primaryKeyValue = primaryKeyParts[1].trim();
                params = keyParams[1].trim(); // The rest of the parameters after the primary key info
            
            if (params == null) {
                return new Result("boolean", false); // Parameters not provided
            }
            else {
                String[] rows = params.split(";"); // Assuming each row is separated by a semicolon
                for (String row : rows) {
                    String[] cells = row.split(",");
                    ConcurrentHashMap<String, String> rowData = new ConcurrentHashMap<>();
                    for (String cell : cells) {
                        String[] splitCell = cell.split("=");
                        if (splitCell.length == 2) {
                            rowData.put(splitCell[0].trim(), splitCell[1].trim());
                        }
                    }

                    table.updateRow(primaryKeyValue, primaryKeyColumn, rowData); // Assuming Table has an insertRow() method that takes a map of column values
                }
                removeTable(tableName); // Remove the table before re-adding it
                addTable(tableName, table); // Re-add the updated table
            }
        }



          return new Result("boolean", true); // Indicate successful update
        }
        else {
            return new Result("boolean", false); // Action not recognized
        }
    }

    




      
    

   
    

    private ArrayList<String> listTables() {
        // Implement logic to list all table names
        ArrayList<String> tableNames = new ArrayList<>();
        for (String tableName : tables.keySet()) {
            tableNames.add(tableName);
        }
        return tableNames;
    }


}
