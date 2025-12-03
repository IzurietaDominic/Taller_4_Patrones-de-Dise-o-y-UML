/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.disenio_strategy;

/**
 *
 * @author Dominic
 */
public class DepartamentoLogistica {

    private LogisticaContexto contexto;

    public DepartamentoLogistica(LogisticaContexto contexto) {
        this.contexto = contexto;
    }

    public void enviarProducto(Producto p, Tienda destino) {
        contexto.distribuirProducto(p, destino);
    }
}
