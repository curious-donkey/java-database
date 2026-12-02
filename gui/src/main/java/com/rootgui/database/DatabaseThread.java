package com.rootgui.database;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

import com.rootgui.database.storage.MainDataBase;

/**
 * Hello world!
 *
 */
public class DatabaseThread extends Thread
{


    private static volatile boolean running = true;
    
    public static final MainDataBase MY_DATABASE = new MainDataBase("MyDatabase");
    
    private static final ArrayList<ServerSocket> servers = new ArrayList<>();
    private static final ArrayList<SocketThreading> socketThreads = new ArrayList<>();

    @Override
    public void run() 
    {
    

        
        MY_DATABASE.initialize();



        System.out.println( "Hello World!" );

        

       try {
        runServer();
    } catch (IOException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
        

        
        


        
    }

    private static void runServer() throws IOException {
        ServerSocket serverSocket = new ServerSocket(55000);
        servers.add(serverSocket);
        running = true;
        while (checkRunningCondition() == true) {
            if (!checkRunningCondition()) {
                break;
            } else {
            try {
                Socket socket = serverSocket.accept();
                SocketThreading socketThreading = new SocketThreading(socket);
                socketThreads.add(socketThreading);
                socketThreading.start();
            } catch (IOException e) {
                e.printStackTrace();
            }
            }
        }
    }

   


    private static boolean checkRunningCondition() {
        // Implement your logic to set running to false if needed
        return running; // or false based on your condition
    }

    public void shutdownServer() {
        // Implement your shutdown logic here
        
        running = false;
        System.out.println("Shutting down server...");


        for (SocketThreading socketThread : socketThreads) {
            socketThread.closeThreads();
            socketThread.closeResources();
        }
        socketThreads.clear();
        for (ServerSocket serverSocket : servers) {
            if (serverSocket != null && !serverSocket.isClosed()) {
                try {
                    serverSocket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        servers.clear();
        MY_DATABASE.close();
        System.out.println("Server shutdown complete.");
    }
  


}
