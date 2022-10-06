/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import org.json.simple.parser.ParseException;
import utils.ConversorJSON;

/**
 *
 * @author matheus
 */
public class ControllerServidor {
    
    
    public String dadosCliente(String mensagem) throws ParseException{
        ConversorJSON conversor = new ConversorJSON();
        
        String nomeJogador = conversor.retornaNomeJogador(mensagem);
        
        return nomeJogador;
    }
}
