package com.rootgui.database.storage;
import java.util.concurrent.ConcurrentHashMap;
public class LogsDataBase {
    

    private final String databaseName;


    private final ConcurrentHashMap<String, Table> logs;


    public LogsDataBase() {
        this.databaseName = "LogsDataBase";
        this.logs = new ConcurrentHashMap<>();
    }

    public String getDatabaseName() {
        return databaseName;
    }

    public Table getLog(String logName) {
        return logs.get(logName);
    }

    public boolean addLog(String logName, Table log) {
        if (logs.containsKey(logName)) {
            return false; // Log already exists
        }
        logs.put(logName, log);
        return true;
    }

    public boolean removeLog(String logName) {
        if (!logs.containsKey(logName)) {
            return false; // Log does not exist
        }
        logs.remove(logName);
        return true;
    }

    public ConcurrentHashMap<String, Table> getAllLogs() {
        return logs;
    }



}
