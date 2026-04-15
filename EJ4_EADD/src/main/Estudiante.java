//EAADD
package main;

public class Estudiante {
   String nombre;
    double calificacion;

    public Estudiante(String nombre, double calificacion) {
        this.nombre = nombre;
        this.calificacion = calificacion;
    }

    public String ObtenerEstado() {
        if (calificacion >= 6.0) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }

    }

}

 
