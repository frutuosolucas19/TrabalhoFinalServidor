/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.io.BufferedReader;
import java.io.IOException;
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

    public void iniciarServer(int porta) throws IOException, ParseException {
        serverSocket = new ServerSocket(porta);
        serverSocket.setReuseAddress(true);

    }

    public String escutarPorta() throws IOException, ParseException {

        String retorno = recebeDados();
        return retorno;
    }

    public static String recebeDados() throws IOException, ParseException, java.text.ParseException {

        socket = serverSocket.accept();
        String clienteIp = socket.getInetAddress().getHostAddress();
        System.out.println(clienteIp + " Conectou neste momento---");

        InputStreamReader in = new InputStreamReader(socket.getInputStream());
        BufferedReader br = new BufferedReader(in);
        //String mensagem = br.readLine();
        return "server ok";

    }

    public static void enviaDados(String msg) throws IOException {

        mensagemDados = new PrintWriter(socket.getOutputStream());
        mensagemDados.println(msg);
        mensagemDados.flush();

    }
}
