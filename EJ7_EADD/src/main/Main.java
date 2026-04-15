/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

/**
 *
 * @author HP
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 Producto miProducto = new Producto("Laptop", 1200.50);
        
        System.out.println("El precio final de la " + miProducto.nombre + " es: $" + miProducto.calcularPrecioFinal());
    }
    
}
