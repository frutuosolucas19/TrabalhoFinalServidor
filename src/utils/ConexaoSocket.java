package utils;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.ParseException;

/**
 *
 * @author Matheus e Lucas
 */
public class ConexaoSocket {

    private static Socket socket;
    private static ServerSocket serverSocket;
    private static ConexaoSocket instance = null;

    private ConexaoSocket() {

    }

    public static ConexaoSocket getInstance() {
        if (instance == null) {
            instance = new ConexaoSocket();
        }
        return instance;
    }

    public void iniciarServer(int porta) throws IOException, ParseException {
        serverSocket = new ServerSocket(porta);
        serverSocket.setReuseAddress(true);

    }

    public static Socket getSocket() {
        return socket;
    }

    public static ServerSocket getServerSocket() {
        return serverSocket;
    }

    public void fecharSocket() throws IOException {
        serverSocket.close();

    }
}
