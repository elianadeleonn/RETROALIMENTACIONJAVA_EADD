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
    Rectangulo rectangulo1= new Rectangulo(10.2, 5.4);
        
        
        double area=rectangulo1.calcularArea();
        System.out.println("El area del rectangulo es: "+ area);
    }
    
}
