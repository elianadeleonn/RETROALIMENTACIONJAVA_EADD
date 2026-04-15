//EADD
package main;

/**
 *
 * @author HP
 */
public class Producto {
    String nombre;
    double precio;
    final double IVA = 0.21;
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public double calcularPrecioFinal() {
        double impuesto = precio * IVA;
        return precio + impuesto;
    }


}


