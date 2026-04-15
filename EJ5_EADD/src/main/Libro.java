//EADD
package main;

public class Libro {

    String titulo;
    String Autor;
    int NumeroPaginas;

    public Libro(String libro, String autor, int NumeroPaginas) {
        this.titulo = titulo;
        this.Autor = Autor;
        this.NumeroPaginas = NumeroPaginas;
    }

    public void MostrarResumen() {
        System.out.println("'" + titulo + "', escrito por " + Autor + ", tiene " + NumeroPaginas + " páginas.");
    }



    
}
