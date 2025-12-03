/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy;

/**
 *
 * @author Dominic
 */
import com.mycompany.disenio_strategy.*;
public class TransporteAutomotriz implements TransporteEstrategia {

    @Override
    public void calcularRuta(Producto p, Tienda t) {
        System.out.println("Calculando ruta automotriz...");
    }

    @Override
    public double calcularCosto() {
        return 15.0;
    }

    @Override
    public int calcularTiempoEntrega() {
        return 40;
    }
}
