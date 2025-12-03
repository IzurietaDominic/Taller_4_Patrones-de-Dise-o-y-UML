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
public interface TransporteEstrategia {
    void calcularRuta(Producto p, Tienda t);
    double calcularCosto();
    int calcularTiempoEntrega();
}

