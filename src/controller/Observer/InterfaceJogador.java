package controller.Observer;

import controller.ControllerJogador;
import java.util.List;

/**
 *
 * @author Matheus e Lucas
 */
public interface InterfaceJogador {
    
    public void dadosJogador(ControllerJogador conJogador, String dado);
    
    public void removeJogador(ControllerJogador conJogador);
    
    public List<ControllerJogador> getConJogadores();
}
