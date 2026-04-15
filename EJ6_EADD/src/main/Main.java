
package main;


public class Main {


    public static void main(String[] args) {
     CuentaBancaria miCuenta = new CuentaBancaria(1000.0);
        System.out.println("Saldo inicial: $" + miCuenta.getSaldo());

        miCuenta.depositar(500.0);
        miCuenta.retirar(200.0);
        miCuenta.retirar(1500.0); 
    }
    
}
