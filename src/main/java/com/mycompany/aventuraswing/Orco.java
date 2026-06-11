/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aventuraswing;

import java.util.Random;

/**
 *
 * @author damt110
 */
public class Orco extends Enemigo {
    public Orco(String tipo, int danioMaximo, int vida, int vidaMaxima) {
        super(tipo, danioMaximo, vida, vidaMaxima);
    }

    @Override
    public int atacar() {
        Random r = new Random();
        int danio = r.nextInt(0, getDanioMaximo()+1);
        return danio;
    }

   
}
