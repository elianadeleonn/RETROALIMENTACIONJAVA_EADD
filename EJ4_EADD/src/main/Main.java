//EADD
package main;

public class Main {


    public static void main(String[] args) {
         Estudiante estudiante1= new Estudiante ("Sofia", 9.2);
         Estudiante estudiante2= new Estudiante ("Daniela", 7.2);

         System.out.println("El estado de "+ estudiante1.nombre+ "es: "+ estudiante1.ObtenerEstado());
         
         System.out.println("El estado de "+ estudiante2.nombre+ "es: "+ estudiante2.ObtenerEstado());
    }
    
}
