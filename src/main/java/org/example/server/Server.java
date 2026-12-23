package org.example.server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args){
        try (ServerSocket server = new ServerSocket(8000)){
            while (true){
                Socket socketClient = server.accept();
                ClientHandler handler = new ClientHandler(socketClient);
                new Thread(handler).start();
            }
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

}
