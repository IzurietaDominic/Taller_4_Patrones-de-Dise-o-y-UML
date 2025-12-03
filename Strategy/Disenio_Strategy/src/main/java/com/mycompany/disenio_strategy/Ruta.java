/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.disenio_strategy;

/**
 *
 * @author Dominic
 */
public class Ruta {

    private Tienda origen;
    private Tienda destino;

    public Ruta(Tienda origen, Tienda destino) {
        this.origen = origen;
        this.destino = destino;
    }

    public Tienda getOrigen() {
        return origen;
    }

    public Tienda getDestino() {
        return destino;
    }
}
