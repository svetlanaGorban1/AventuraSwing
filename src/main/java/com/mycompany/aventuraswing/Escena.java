/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aventuraswing;

/**
 *
 * @author damt110
 */
public class Escena {

    private String nombre;
    private String descripcion;
    private Enemigo enemigo;
    private boolean visitada;
    private String rutaImagen;

    public Escena(String nombre, String descripcion, Enemigo enemigo, boolean visitada, String rutaImagen) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.enemigo = enemigo;
        this.visitada = visitada;
        this.rutaImagen = rutaImagen;
    }
    
 public Escena(String nombre, String descripcion, boolean visitada, String rutaImagen) {
        this.nombre = nombre;
        this.descripcion = descripcion;       
        this.visitada = visitada;
        this.rutaImagen = rutaImagen;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Enemigo getEnemigo() {
        return enemigo;
    }

    public void setEnemigo(Enemigo enemigo) {
        this.enemigo = enemigo;
    }

    public boolean isVisitada() {
        return visitada;
    }

    public void setVisitada(boolean visitada) {
        this.visitada = visitada;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public void setRutaImagen(String rutaImagen) {
        this.rutaImagen = rutaImagen;
    }

}
