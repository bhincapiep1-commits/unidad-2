/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3;

/**
 *
 * @author black
 */
public class MainGerente {
   public static void main(String[] args) {

        Empleado empleado1 =
                new Empleado("Carlos", 2500);

        Gerente gerente1 =
                new Gerente("Ana", 5000, "Ventas");

        empleado1.mostrarDetalles();

        System.out.println();

        gerente1.mostrarDetalles();
    } 
}
