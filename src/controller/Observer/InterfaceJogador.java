    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package controller.Observer;

import controller.ControllerJogador;

/**
 *
 * @author matheus
 */
public interface InterfaceJogador {
    
    public void dadosJogador(ControllerJogador conJogador, String dado);
    
    public void removeJogador(ControllerJogador conJogador);
}
