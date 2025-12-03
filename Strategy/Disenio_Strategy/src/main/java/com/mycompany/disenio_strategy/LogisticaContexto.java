/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.disenio_strategy;

import Strategy.*;


/**
 *
 * @author Dominic
 */
public class LogisticaContexto {

    private TransporteEstrategia estrategiaActual;

    public void setEstrategia(TransporteEstrategia e) {
        this.estrategiaActual = e;
    }

    public void distribuirProducto(Producto p, Tienda destino) {
        if (estrategiaActual == null) {
            System.out.println("No se ha establecido una estrategia de transporte.");
            return;
        }
        estrategiaActual.calcularRuta(p, destino);
        System.out.println("Costo: " + estrategiaActual.calcularCosto());
        System.out.println("Tiempo estimado: " + estrategiaActual.calcularTiempoEntrega());
    }

    public void ejecutarDistribucion() {
        System.out.println("Ejecutando proceso logístico...");
    }
}
