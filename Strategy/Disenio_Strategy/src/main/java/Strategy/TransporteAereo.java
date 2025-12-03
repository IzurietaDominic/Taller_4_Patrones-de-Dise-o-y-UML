/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy;

import com.mycompany.disenio_strategy.*;

/**
 *
 * @author Dominic
 */
public class TransporteAereo implements TransporteEstrategia {

    @Override
    public void calcularRuta(Producto p, Tienda t) {
        System.out.println("Calculando ruta aérea...");
    }

    @Override
    public double calcularCosto() {
        return 100.0;
    }

    @Override
    public int calcularTiempoEntrega() {
        return 10;
    }

   
}
