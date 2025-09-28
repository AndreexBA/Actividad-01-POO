/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package avance.pkg1;

/**
 *
 * @author fabri
 */
public class Producto {
    private String nombre;
    private int cantidad;

    // Constructor
    public Producto(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // Mostrar información
    public void mostrarProducto() {
        System.out.println("Producto: " + nombre + " | Cantidad: " + cantidad);
    }
}
