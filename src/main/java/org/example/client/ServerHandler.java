package org.example.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;


public class ServerHandler implements Runnable{
    Socket clientSocket;
    String username;

    public ServerHandler(Socket clientSocket){
        this.clientSocket = clientSocket;
    }


    @Override
    public void run(){
        try {
            BufferedReader in =  new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            String serverWord;
            while(true){
                serverWord = in.readLine();
                if (serverWord.equals(null)){
                    break;
                }
                System.out.print('\r');
                System.out.println(serverWord);
                System.out.print("> ");
            }
        }catch(IOException e){
            System.out.println("Server not listen " + e.getMessage());
        }
    }
}
