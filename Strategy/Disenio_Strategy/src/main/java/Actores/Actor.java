/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actores;

/**
 *
 * @author Dominic
 */
import com.mycompany.disenio_strategy.*;
public abstract class Actor {
    private Producto productoConsultado;

    public void consultarProducto(Producto p) {
        this.productoConsultado = p;
    }
}
