package controller;


import java.util.List;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.simple.JSONObject;
import controller.Observer.InterfaceJogador;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author matheus
 */
public class ControllerDadosJogadores implements InterfaceJogador{
    private List<ControllerJogador> conJogadores;
    
    
    public ControllerDadosJogadores(){
        conJogadores = new ArrayList<ControllerJogador>();
    }
    
    public void addJogador(ControllerJogador conJogador) throws IOException{
        System.out.println("Adicionando jogador à lista");
        conJogadores.add(conJogador);
        imprimeLista();
        localizacaoJogador(conJogador);
        buscarJogadores(conJogador);
    }
    
    @Override
    public void dadosJogador(ControllerJogador conJogador, String dado){
        try {
            enviarDadosJogador(conJogador, dado);
        } catch (IOException ex) {
            Logger.getLogger(ControllerDadosJogadores.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public synchronized void enviarDadosJogador(ControllerJogador conJogador, String dado) throws IOException{
        for(ControllerJogador cJ : conJogadores){
            if(cJ != conJogador) {
                //System.out.println("Enviando mensagem para o cliente: " + dado);
                cJ.enviaDados(dado);
            }
        }
    }
    
    private void localizacaoJogador(ControllerJogador conJogador) throws IOException{
        System.out.println("Enviando localização do jogador");
        JSONObject json = new JSONObject();
        try {
            json.put("id", conJogador.getNomeJogador());
            json.put("operacao", "localizacaoJogador");
            JSONObject pos = new JSONObject();
            synchronized (conJogador.jogadorPosicao) {
                pos.put("X", conJogador.jogadorPosicao.x);
                pos.put("Y", conJogador.jogadorPosicao.y);
                pos.put("Z", conJogador.jogadorPosicao.z);
            }
            json.put("posicao", pos);
            JSONObject rot = new JSONObject();
            synchronized (conJogador.jogadorRotacao) {
                rot.put("X", conJogador.jogadorRotacao.x);
                rot.put("Y", conJogador.jogadorRotacao.y);
                rot.put("Z", conJogador.jogadorRotacao.z);
                rot.put("W", conJogador.jogadorRotacao.w);
            }
            json.put("rotacao", rot);
            enviarDadosJogador(conJogador, json.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void buscarJogadores(ControllerJogador conJogador) throws IOException{
        System.out.println("Trazer todos os jogadores");
        for(ControllerJogador cJ : conJogadores){
            if(cJ != conJogador) {
                JSONObject json = new JSONObject();
                try {
                    json.put("id", cJ.getNomeJogador());
                    json.put("operacao", "localizacaoJogador");
                    JSONObject pos = new JSONObject();
                        pos.put("X", cJ.jogadorPosicao.x);
                        pos.put("Y", cJ.jogadorPosicao.y);
                        pos.put("Z", cJ.jogadorPosicao.z);

                    json.put("posicao", pos);
                    JSONObject rot = new JSONObject();
                        rot.put("X", cJ.jogadorRotacao.x);
                        rot.put("Y", cJ.jogadorRotacao.y);
                        rot.put("Z", cJ.jogadorRotacao.z);
                        rot.put("W", cJ.jogadorRotacao.w);

                    json.put("rotacao", rot);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                conJogador.enviaDados(json.toString());
            }
        }
    }
    
    public void imprimeLista(){
        for(ControllerJogador cJ : conJogadores){
            System.out.println(cJ);
    }
    }
    
    @Override
    public void removeJogador(ControllerJogador conJogador){
        conJogadores.remove(conJogador);
    }
}
