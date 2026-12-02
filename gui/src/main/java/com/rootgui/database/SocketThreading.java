package com.rootgui.database;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

import com.rootgui.database.socketnetworking.ReadThread;
import com.rootgui.database.socketnetworking.WriteThread;
public class SocketThreading extends Thread {


    private WriteThread writeThread;
    private ReadThread readThread;

    private final Socket connection;

    public SocketThreading(Socket connection) {
        this.connection = connection;
    }
   

    public void closeResources() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void closeThreads() {
        try {
            if (readThread != null && readThread.isAlive()) {
                readThread.interrupt();
            }
            if (writeThread != null && writeThread.isAlive()) {
                writeThread.interrupt();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public synchronized void run() {
        System.out.println("Accepted connection from " + connection.getInetAddress());

        System.out.println("Accepted connection from " + connection.getInetAddress());

        try {
                InputStream inputStream = connection.getInputStream();
                OutputStream outputStream = connection.getOutputStream();
                this.readThread = new ReadThread(inputStream);
                this.readThread.start();
                this.readThread.join();
                this.writeThread = new WriteThread(outputStream, this.readThread);
                this.writeThread.start();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            e.printStackTrace();
        }

        



    }
}
