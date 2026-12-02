package com.rootgui.database.storage;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
public class Table {


    
    private final String tableName;


    private String primaryKeyColumn;

    

    private final ArrayList<String> primaryKeyColumns = new ArrayList<>();

    private final ArrayList<String> columnHeaders = new ArrayList<>();
        // Key represents column name, value represents column position

    private final ArrayList<ConcurrentHashMap<String, String>> data;
        // Outer HashMap key represents row number, inner HashMap represents column-number to value mapping.


    public Table(String tableName, ArrayList<String> columnHeaders, ArrayList<String> primaryKeyColumns) {
        this.tableName = tableName;
        this.columnHeaders.addAll(columnHeaders);
        this.data = new ArrayList<>();
        this.primaryKeyColumns.addAll(primaryKeyColumns);
        this.primaryKeyColumns.add("rowNumber");
    }

    public String getPrimaryKeyColumn() {
        return primaryKeyColumn;
    }

    public String getTableName() {
        return tableName;
    }
    
    public ConcurrentHashMap<String, String> getRow(String primaryKeyValue, String primaryKeyColumn) {
        if (!columnHeaders.contains(primaryKeyColumn)) {
            System.out.println("Column " + primaryKeyColumn + " does not exist in the table");
            return new ConcurrentHashMap<>();
        }
        if (!primaryKeyColumns.contains(primaryKeyColumn)) {
            System.out.println("Column " + primaryKeyColumn + " is not a primary key column");
            return new ConcurrentHashMap<>();
        }else {
            return data.stream()
                .filter(r -> r.get(primaryKeyColumn).equals(primaryKeyValue))
                .findFirst()
                .orElse(null);
        }
    }

    // need to write a method to get multiple rows at once based on a criteria
        // method overloading may need to be done in order to do more complex queries
        // but for now, queries will be limited to those based on the primary key column

    
     
    public void addRow(ConcurrentHashMap<String, String> rowData) {
        rowData.put("rowNumber", String.valueOf(data.size()));
        data.add(rowData);
    }
    
    public void designatePrimaryKeyColumn(String columnName) {
        if (!columnHeaders.contains(columnName)) {
            System.out.println("Column " + columnName + " does not exist in the table");
            return;
        }
        if (!primaryKeyColumns.contains(columnName)) {
            primaryKeyColumns.add(columnName);
        }else {
            primaryKeyColumn = columnName;
        }
    }
    

    public void deleteRow(String columnValue, String primaryKeyColumn) {
        if (!primaryKeyColumns.contains(primaryKeyColumn)) {
            System.out.println("Column " + primaryKeyColumn + " is not a primary key column");
        }else {
        data.removeIf(row -> row.get(primaryKeyColumn).equals(columnValue));
        }
    }

    public boolean updateRow(String primaryKeyValue, String primaryKeyColumn, ConcurrentHashMap<String, String> newData) {
        if (!primaryKeyColumns.contains(primaryKeyColumn)) {
            System.out.println("Column " + primaryKeyColumn + " is not a primary key column");
            return false;
        } else {
        ConcurrentHashMap<String, String> row = data.stream()
            .filter(r -> r.get(primaryKeyColumn).equals(primaryKeyValue))
            .findFirst()
            .orElse(null);
        data.removeIf(r -> r.get(primaryKeyColumn).equals(primaryKeyValue));
        if (row != null) {
            row.putAll(newData);
            data.add(row);
            return true;
        } else {
            return false;
        }
        }
    }

    ArrayList<ConcurrentHashMap<String, String>> getMultipleRows(String rowValue, String keyValue) {
        ArrayList<ConcurrentHashMap<String, String>> result = new ArrayList<>();
        for (ConcurrentHashMap<String, String> row : data) {
            if (row.containsKey(keyValue) && row.get(keyValue).equals(rowValue)) {
                result.add(row);
            }
        }
        return result;
    }


    ArrayList<ConcurrentHashMap<String, String>> getAllRows() {
        return new ArrayList<>(data);
    }

}

