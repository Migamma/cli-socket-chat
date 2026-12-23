package org.example.server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args){

        try (ServerSocket server = new ServerSocket(8000);
             Socket clientSocket = server.accept();
             BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream()));){
            String word = in.readLine();
            do {
                System.out.println("Client word: " + word);
                out.write(word + "\n");
                out.flush();
                word = in.readLine();
            }while(!word.equals("exit") && word != null);
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

}
