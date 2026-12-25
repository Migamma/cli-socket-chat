package org.example.server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Server {
    private static final List<ClientHandler> clients = new CopyOnWriteArrayList<>();

    public static void main(String[] args){
        try (ServerSocket server = new ServerSocket(Integer.parseInt(args[0]))){
            while (true){
                Socket socketClient = server.accept();
                ClientHandler handler = new ClientHandler(socketClient);
                clients.add(handler);
                new Thread(handler).start();
            }
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public static void broadcast(String message, ClientHandler sender) {
        for (ClientHandler client: clients){
            if (client.equals(sender)){
                continue;
            }
            client.sendMessage(sender.getUserName(), message);
        }
    }

    public static void clientRemove(ClientHandler client){
        clients.remove(client);
    }


}
