package utils;

import controller.ControllerJogador;
import java.util.List;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

/**
 *
 * @author Matheus e Lucas
 */
public class ConversorJSON {

    private TempoUtils tempo = new TempoUtils();

    /*
    public String retornaPosicaoComecoJSON(String id, ){
         JSONObject json = new JSONObject();
            json.put("operacao", "iniciar");
            json.put("id", id);
            JSONObject pos = new JSONObject();
            pos.put("X", jogadorPosicao.x);
            pos.put("Y", jogadorPosicao.y);
            pos.put("Z", jogadorPosicao.z);
            json.put("posicao", pos);
            JSONObject rot = new JSONObject();
            rot.put("X", jogadorRotacao.x);
            rot.put("Y", jogadorRotacao.y);
            rot.put("Z", jogadorRotacao.z);
            rot.put("W", jogadorRotacao.w);
            json.put("rotacao", rot);
    }*/
    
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
        jsonChat.put("mensagemChat", tempo.retornaTempo() + "- " + id + chat);

        return jsonChat.toJSONString();
    }

    public String retornaListaJogadoresJSON(List<ControllerJogador> jogadores, String id) {
        String stringLista = "";
        JSONObject jsonLista = new JSONObject();
        jsonLista.put("operacao", "listaJogadores");
        jsonLista.put("id", id);
        for (ControllerJogador cJ : jogadores) {
            stringLista += cJ.getNomeJogador() + "-------------------------------------------- ONLINE" + "\n";
        }
        jsonLista.put("stringLista", stringLista);
        return jsonLista.toJSONString();
    }
    
    public String retornaExpulsarJSON(String id){
        JSONObject jsonChat = new JSONObject();
        jsonChat.put("operacao", "expulsar");
        jsonChat.put("id", id);

        return jsonChat.toJSONString();
    }

}
