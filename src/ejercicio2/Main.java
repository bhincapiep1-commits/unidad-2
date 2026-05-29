/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author black
 */
public class Main {
    public static void main(String[] args) {

        Gerente gerente = new Gerente("Carlos", 500000);
        Vendedor vendedor = new Vendedor("Andres", 2000000);

        gerente.mostrarDetalles();
        vendedor.mostrarDetalles();
    }
}
