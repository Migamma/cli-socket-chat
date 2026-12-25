package org.example.client;


import java.io.*;
import java.net.Socket;
public class Client {

    public static void main(String[] args){
        try (Socket clientSocket = new Socket("localhost", Integer.parseInt(args[0]));
             BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream()))) {
            String word;
            String username = "";
            while (username.trim().isEmpty()){
                System.out.print("Enter nick: ");
                username = reader.readLine();
                out.write(username + "\n");
                out.flush();
            }
            ServerHandler serverHand = new ServerHandler(clientSocket);
            Thread thread  = new Thread(serverHand);
            thread.setDaemon(true);
            thread.start();
            do {
                System.out.print("> ");
                word = reader.readLine();
                out.write(word + "\n");
                out.flush();
                if (word.equals("exit")){
                    break;
                }
            } while (!word.equals("exit"));
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
