/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import controller.ControllerJogador;
import controller.ControllerDadosJogadores;
import java.io.IOException;
import java.net.Socket;
import java.text.ParseException;
import utils.ConexaoSocket;
import view.ViewPrincipalServidor;

/**
 *
 * @author matheus
 */
public class PrincipalServidor {

    private static ViewPrincipalServidor viewPrincipalServidor;

    public static void main(String[] args) throws IOException, ParseException, java.text.ParseException, org.json.simple.parser.ParseException, InterruptedException {
        ControllerDadosJogadores conDadosJogadores = new ControllerDadosJogadores();
        viewPrincipalServidor = new ViewPrincipalServidor();
        int portaServidor = -1;

        //While para fazer a verificação da porta que o usuário digitar
        while (portaServidor == -1) {
            viewPrincipalServidor.setVisible(true);
            portaServidor = viewPrincipalServidor.getPorta();
        }

        //Boollean para mostrar que o viewPrincipalServidor está ativo
        Boolean b = viewPrincipalServidor.isActive();

        //Inicia a conexão ServerSocket com a porta que o usuário escolheu
        ConexaoSocket conexaoSocket = ConexaoSocket.getInstance();
        conexaoSocket.iniciarServer(portaServidor);

        /*While para ficar escutando enquanto a tela do viewPrincipalServidor estiver ativa,
        ficará escutando até achar uma conexão socket*/
        while (b == true) {

            System.out.println("Esperando uma conexão...");
            Socket socket = ConexaoSocket.getServerSocket().accept();
            System.out.println("Conexão feita...");
            /*Quando achou uma conexão ele passa a instância do socket, a instância do ControllerDadosJogadores e
            a instância do ViewPrincipalServidor no construtor do ControllerJogador para criar o jogador
            no mapa*/
            ControllerJogador conJogador = new ControllerJogador(socket, conDadosJogadores, viewPrincipalServidor);
            //Adicionara a instância do ControllerJogador na lista de Jogadores que está no ControllerDadosJogadores
            conDadosJogadores.addJogador(conJogador);
        }
    }

}
