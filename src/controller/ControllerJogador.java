package controller;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import model.JogadorPosicao;
import model.JogadorRotacao;
import org.json.JSONException;
import org.json.JSONObject;
import view.ViewPrincipalServidor;
import java.text.ParseException;
import controller.Observer.InterfaceJogador;
import controller.Observer.InterfaceServidor;
import java.net.SocketException;
import java.util.logging.Level;
import java.util.logging.Logger;
import utils.ConversorJSON;
import utils.ConversorUtils;
import utils.TempoUtils;

/**
 *
 * @author Matheus e Lucas
 */
public class ControllerJogador extends Thread {

    private InterfaceJogador interfaceJogador;
    private InterfaceServidor interfaceServidor;
    public volatile JogadorPosicao jogadorPosicao;
    public volatile JogadorRotacao jogadorRotacao;
    private String id;
    private Socket socket;
    private OutputStream outputStream;
    private InputStream inputStream;
    private ControllerServidor conServidor;
    private TempoUtils tempo = new TempoUtils();
    private ConversorJSON conversorJson;
    private ConversorUtils conversorUtils;
    long timer1 = 0l;
    long timer2 = 0l;


    /*Construtor responsável por instanciar e vincular cada instância. Responsável também em pegar o nome do Jogador
    que o cliente enviou e atribuir na variável nome e também iniciar a Thread para ficar recebendo a posição do cliente*/
    public ControllerJogador(Socket socket, ControllerDadosJogadores conDadosJogadores, ViewPrincipalServidor viewPrincipalServidor) throws IOException, ParseException, org.json.simple.parser.ParseException, InterruptedException {
        this.socket = socket;
        this.socket.setTcpNoDelay(true);
        interfaceJogador = conDadosJogadores;
        interfaceServidor = viewPrincipalServidor;
        jogadorPosicao = new JogadorPosicao();
        jogadorRotacao = new JogadorRotacao();
        conServidor = new ControllerServidor();
        conversorJson = new ConversorJSON();
        conversorUtils = new ConversorUtils();
        //Recebe os dados que o cliente enviou ao servidor
        String nomeCliente = conServidor.dadosCliente(recebeDados());
        //O id recebeu o nome que o cliente definiu lá na tela da Unity
        this.id = nomeCliente;
        nomeCliente += " conectou neste momento";
        //Notifica para atualizar o Log do servidor conforme o nome do cliente que veio da Unity
        interfaceServidor.atualizaLog("[" + tempo.retornaTempo() + "] " + nomeCliente + "\n");
        //Cria as coordenadas para o jogador nascer no mapa
        posicaoComeco();
        //Envia dados de volta ao cliente para atualizar o chat do cliente
        String retornoClientes = conversorJson.retornaChatJSON(" conectou neste momento", id);
        interfaceJogador.dadosJogador(ControllerJogador.this, retornoClientes);
        //Inicia a Thread do Jogador
        this.start();
    }

    private void posicaoComeco() throws IOException {
        try {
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
            enviaDados(json.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void enviaDados(String msg) throws IOException {
        System.out.println("Enviando mensagem para o cliente: " + msg);
        outputStream = socket.getOutputStream();
        try {
            byte[] bytes = msg.getBytes();
            byte[] bytesSize = conversorUtils.intToByteArray(msg.length());
            outputStream.write(bytesSize, 0, 4);
            outputStream.write(bytes, 0, bytes.length);
            outputStream.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String recebeDados() throws IOException, ParseException, java.text.ParseException, org.json.simple.parser.ParseException {

        inputStream = socket.getInputStream();
        byte[] bytes = new byte[1024];
        int data = inputStream.read(bytes);
        String mensagem = new String(bytes, 0, data);
        System.out.println("Mensagem recebida do cliente: " + mensagem);

        return mensagem;

    }

    public String getNomeJogador() {
        return id;
    }

    @Override
    public void run() {
        super.run();
        byte[] bytes = new byte[1024];
        String operacaoCliente;
        int data;
        

        while (!socket.isClosed()) {
            try {
                
                
                inputStream = socket.getInputStream();
                data = inputStream.read(bytes);

                if (data != -1) {
                    String string = new String(bytes, 0, data);
                    System.out.println("Mensagem recebida do cliente: " + string);
                    JSONObject jsonObject = new JSONObject(string);
                    operacaoCliente = jsonObject.optString("operacao");
                    if ("mover".equals(operacaoCliente)) {
                        JSONObject pos = jsonObject.optJSONObject("posicao");
                        jogadorPosicao.x = pos.optString("X");
                        jogadorPosicao.y = pos.optString("Y");
                        jogadorPosicao.z = pos.optString("Z");

                        JSONObject rot = jsonObject.optJSONObject("rotacao");
                        jogadorRotacao.x = rot.optString("X");
                        jogadorRotacao.y = rot.optString("Y");
                        jogadorRotacao.z = rot.optString("Z");
                        jogadorRotacao.w = rot.optString("W");

                        interfaceJogador.dadosJogador(ControllerJogador.this, string);

                    } else if ("chat".equals(operacaoCliente)) {
                        interfaceJogador.dadosJogador(ControllerJogador.this, string);

                    } else if ("listaJogadores".equals(operacaoCliente)) {
                        enviaDados(conversorJson.retornaListaJogadoresJSON(interfaceJogador.getConJogadores(), id));

                    } else if ("sair".equals(operacaoCliente)) {
                        interfaceJogador.dadosJogador(ControllerJogador.this, string);
                        String chatSair = conversorJson.retornaChatJSON(" se desconectou da partida", id);
                        interfaceJogador.dadosJogador(ControllerJogador.this, chatSair);
                        socket.close();
                        outputStream.close();
                        inputStream.close();
                        interfaceJogador.removeJogador(ControllerJogador.this);
                    }
                }

            } catch (IOException e) {
                e.printStackTrace();
                break;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        System.out.println(id + " desconectou");
        interfaceServidor.atualizaLog("[" + tempo.retornaTempo() + "] " + id + " desconectou do servidor\n");
    }
    
    public void definirTempoLimite() throws IOException{
        Boolean opcao = true;
        while(opcao == true){
             if((timer1 - timer2) == 20000l){
                    expulsarJogador();
                }
        }
    }

    public void expulsarJogador() throws IOException {
            enviaDados(conversorJson.retornaExpulsarJSON(id));
            String chatSair = conversorJson.retornaChatJSON(" se desconectou da partida", id);
            interfaceJogador.dadosJogador(ControllerJogador.this, chatSair);
            interfaceJogador.removeJogador(ControllerJogador.this);
                  
    }

}
