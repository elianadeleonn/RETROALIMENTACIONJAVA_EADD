//EADD
package main;

/**
 *
 * @author HP
 */
public class Pelicula {
    String titulo;
    String director;
    String genero;

    public Pelicula(String titulo, String director, String genero) {
        this.titulo = titulo;
        this.director = director;
        this.genero = genero;
    }

    public void mostrarFicha() {
        System.out.println("----- Ficha Técnica -----");
        System.out.println("Título: " + titulo);
        System.out.println("Director: " + director);
        System.out.println("Género: " + genero);
        System.out.println("-------------------------");
    }


}

