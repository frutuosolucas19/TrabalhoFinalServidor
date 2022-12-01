/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import controller.Observer.InterfaceServidor;
import java.util.Calendar;

/**
 *
 * @author matheus
 */
public class TempoUtils{
        private String retornoTempo;
        private int segundos;
        private int minutos;
        private int horas;
        private Calendar data;
        
        public String retornaTempo(){ 
                data = Calendar.getInstance();
                horas = data.get(Calendar.HOUR_OF_DAY);
                minutos = data.get(Calendar.MINUTE);
                segundos = data.get(Calendar.SECOND);
                //System.out.println(horas + ":" + minutos + ":" + segundos);
                retornoTempo = horas + ":" + minutos + ":" + segundos;
                return retornoTempo;
        }
}
