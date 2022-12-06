package controller;

import org.json.simple.parser.ParseException;
import utils.ConversorJSON;

/**
 *
 * @author Matheus e Lucas
 */
public class ControllerServidor {

    ConversorJSON conversor;

    public String dadosCliente(String mensagem) throws ParseException {
        conversor = new ConversorJSON();

        String operacao = conversor.retornaOperacao(mensagem);

        switch (operacao) {
            case "nomeJogador" -> {
                return conversor.retornaNomeJogador(mensagem);
            }
            default ->
                System.out.println("Nenhuma operação do cliente foi reconhecida pelo servidor!");
        }
        return "Nenhuma operação do cliente foi reconhecida pelo servidor!";
    }
}
