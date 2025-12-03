/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.disenio_strategy;

/**
 *
 * @author Dominic
 */
public class Tienda {

    private Inventario inventario;
    private Bodega bodega;

    public Tienda() {
        this.inventario = new Inventario();
        this.bodega = new Bodega();
    }

    public Inventario getInventario() {
        return inventario;
    }

    public Bodega getBodega() {
        return bodega;
    }
}
