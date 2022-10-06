/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import controller.ControllerServidor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author matheus
 */
public class ConexaoSocket {

    private static Socket socket;
    private static ServerSocket serverSocket;
    private static PrintWriter mensagemDados;
    private static ControllerServidor controllerServer;
    private static InputStream inputStream;

    public void iniciarServer(int porta) throws IOException, ParseException {
        serverSocket = new ServerSocket(porta);
        serverSocket.setReuseAddress(true);

    }

    public String escutarPorta() throws IOException, ParseException, org.json.simple.parser.ParseException {
        String retorno = recebeDados();
        return retorno;
    }

    public static String recebeDados() throws IOException, ParseException, java.text.ParseException, org.json.simple.parser.ParseException {

        socket = serverSocket.accept();
        String clienteIp = socket.getInetAddress().getHostAddress();
        inputStream = socket.getInputStream();
        
        byte[] bytes = new byte[2000];
        int data = inputStream.read(bytes);
        String mensagem = new String(bytes, 0 , data);
        System.out.println(mensagem);
        
        controllerServer = new ControllerServidor();
        String resposta = controllerServer.dadosCliente(mensagem);
        return resposta + " conectou neste momento -----\n";

    }

    public static void enviaDados(String msg) throws IOException {

        mensagemDados = new PrintWriter(socket.getOutputStream());
        mensagemDados.println(msg);
        mensagemDados.flush();

    }
}
