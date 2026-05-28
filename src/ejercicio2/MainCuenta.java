/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author black
 */
public class MainCuenta {
    public static void main(String[] args) {

        CuentaBancaria cuenta =
                new CuentaBancaria("12345", 5000, "Ahorros");

        cuenta.mostrarDetalles();

        System.out.println(cuenta.numeroCuenta);

        System.out.println(cuenta.saldo);
    }
}

