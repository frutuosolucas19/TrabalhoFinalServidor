/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

/**
 *
 * @author matheus
 */
public class ConversorJSON {
    private TempoUtils tempo = new TempoUtils();

    public String retornaOperacao(String mensagem) throws ParseException {
        JSONObject jsonObjeto;
        JSONParser parser = new JSONParser();
        jsonObjeto = (JSONObject) parser.parse(mensagem);

        String operacao = (String) jsonObjeto.get("operacao");

        if (operacao != null) {
            return operacao;
        } else {
            return "";
        }
    }
    
    public String retornaNomeJogador(String mensagem) throws ParseException {
        JSONObject jsonObjeto;
        JSONParser parser = new JSONParser();
        jsonObjeto = (JSONObject) parser.parse(mensagem);

        String nomeJogador = (String) jsonObjeto.get("nome");

        if (nomeJogador != null) {
            return nomeJogador;
        } else {
            return "";
        }
    }
    
    public String retornaChatJSON(String chat, String id) {

        JSONObject jsonChat = new JSONObject();
        jsonChat.put("operacao", "chat");
        jsonChat.put("id", id);
        jsonChat.put("mensagemChat", tempo.retornaTempo() + ": " + chat);

        return jsonChat.toJSONString();
    }
}
