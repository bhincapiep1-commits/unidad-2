/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author black
 */
public abstract class Figura {
    public abstract double calcularArea();

    public void mostrarArea() {
        System.out.println("El area es: " + calcularArea());
    }
}
