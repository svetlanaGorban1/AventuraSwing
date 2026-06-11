/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aventuraswing;

/**
 *
 * @author artla
 */
public class jefeFinal extends Enemigo implements Defenible {

    public jefeFinal(String tipo, int danioMaximo, int vida, int vidaMaxima) {
        super(tipo, danioMaximo, vida, vidaMaxima);
    }
    
     @Override
    public int modificarDanioRecibido(int danio) {
        int danioNuevo = danio-2;
        return danioNuevo;
}
}
