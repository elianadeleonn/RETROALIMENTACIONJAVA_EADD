
package main;


public class Main {

    public static void main(String[] args) {
        Mascota perro = new Mascota("Fido", "Perro");
        Mascota gato = new Mascota("Misi", "Gato");
        Mascota hamster = new Mascota("Pipo", "Hámster");

        perro.hacerSonido();
        gato.hacerSonido();
        hamster.hacerSonido();
    }
    
}
