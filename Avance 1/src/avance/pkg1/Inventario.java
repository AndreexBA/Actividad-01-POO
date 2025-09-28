/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package avance.pkg1;

import java.util.ArrayList;

/**
 *
 * @author fabri
 */
public class Inventario {
     private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(String nombre, int cantidad) {
        Producto existente = buscarProducto(nombre);
        if (existente != null) {
            existente.setCantidad(existente.getCantidad() + cantidad);
        } else {
            productos.add(new Producto(nombre, cantidad));
        }
    }

    public Producto buscarProducto(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public void venderProducto(String nombre, int cantidad) {
        Producto p = buscarProducto(nombre);
        if (p != null) {
            if (p.getCantidad() >= cantidad) {
                p.setCantidad(p.getCantidad() - cantidad);
                System.out.println("Venta realizada. Quedan " + p.getCantidad() + " unidades.");
            } else {
                System.out.println("No hay suficiente stock para vender.");
            }
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    public void mostrarInventario() {
        System.out.println("=== Inventario Actual ===");
        for (Producto p : productos) {
            p.mostrarProducto();
        }
    }
}
