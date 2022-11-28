/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.ParseException;

/**
 *
 * @author matheus
 */
public class ConexaoSocket {

    private static Socket socket;
    private static ServerSocket serverSocket;
    private static InputStream inputStream;
    private static OutputStream outputStream;
    private static ConexaoSocket instance = null;
    
    private ConexaoSocket(){
        
    }
    
    public static ConexaoSocket getInstance(){
        if(instance == null){
            instance = new ConexaoSocket();
        }
        return instance;
    }

    public void iniciarServer(int porta) throws IOException, ParseException {
        serverSocket = new ServerSocket(porta);
        serverSocket.setReuseAddress(true);

    }
    
    public static Socket getSocket() {
        return socket;
    }

    public static ServerSocket getServerSocket() {
        return serverSocket;
    }
      
}
