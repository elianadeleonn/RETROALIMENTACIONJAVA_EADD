//EADD
package main;

public class Rectangulo {
    double alto;
    double ancho;
    
    public Rectangulo(double alto, double ancho){
        this.alto= alto;
        this.ancho=ancho;
    }
    public double calcularArea(){
        return alto*ancho;
    }
   
}
