/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import java.io.IOException;
import java.text.ParseException;
import utils.ConexaoSocket;
import view.ViewPrincipalServidor;

/**
 *
 * @author matheus
 */
public class PrincipalServidor {

    private static ViewPrincipalServidor viewPrincipalServidor;

    public static void main(String[] args) throws IOException, ParseException, java.text.ParseException, org.json.simple.parser.ParseException {

        viewPrincipalServidor = new ViewPrincipalServidor();
        int portaServidor = 0;
        
        while (portaServidor == 0) {
            viewPrincipalServidor.setVisible(true);
            portaServidor = viewPrincipalServidor.getPorta();
        }
        
        Boolean b = viewPrincipalServidor.isActive();
        
        ConexaoSocket conexaoSocket = new ConexaoSocket();
        conexaoSocket.iniciarServer(portaServidor);
        while (b == true) {
            if (portaServidor != 0) {

                String msg = conexaoSocket.escutarPorta();
                viewPrincipalServidor.textAreaLog.append(msg);
            }
        }
    }

}
