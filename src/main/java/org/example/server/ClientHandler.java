package org.example.server;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable{
    private  Socket clientSocket;
    private  BufferedWriter out;

    public ClientHandler(Socket clientSocket){
        this.clientSocket = clientSocket;
    }
    @Override
    public void run(){
        try (Socket socket = this.clientSocket;
             BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream()))){
            this.out = writer;
            String message = in.readLine();
            do {
                System.out.println("Client message: " + message);
                Server.broadcast(message, this);
                message = in.readLine();
            }while(message != null&& !message.equals("exit"));
        } catch (IOException e){
            System.out.println("Client disconnect " + e.getMessage());
        } finally {
            Server.clientRemove(this);
        }
    }

    public synchronized void sendMessage(String message){
        try {
            out.write(message + "\n");
            out.flush();
        } catch (IOException e){
            System.out.println("Client don`t put message " + e.getMessage());
        }
    }
}
