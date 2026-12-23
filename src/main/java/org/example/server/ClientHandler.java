package org.example.server;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable{
    private Socket clientSocket;

    public ClientHandler(Socket clientSocket){
        this.clientSocket = clientSocket;
    }
    @Override
    public void run(){
        try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream()));){
            String word = in.readLine();
            do {
                System.out.println("Client word: " + word);
                out.write(word + "\n");
                out.flush();
                word = in.readLine();
            }while(word != null&& !word.equals("exit"));
        } catch (IOException e){
            System.out.println("Client disconnect " + e.getMessage());
        }
    }
}
