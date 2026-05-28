/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author black
 */
public class MainEmpleado {
    public static void main(String[] args) {

        Empleado emp1 = new Empleado("Carlos", 2500);

        System.out.println("Empleado: " + emp1.nombre);

        emp1.setSalario(3000);

        emp1.mostrarInformacion();
    }
}

