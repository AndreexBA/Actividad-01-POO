/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package avance.pkg1;

import java.util.Scanner;

/**
 *
 * @author fabri
 */
public class Avance1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Inventario inventario = new Inventario();

        int opcion;
        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Ingresar producto");
            System.out.println("2. Vender producto");
            System.out.println("3. Mostrar inventario");
            System.out.println("4. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del producto: ");
                    String nombre = sc.nextLine();
                    System.out.print("Cantidad: ");
                    int cantidad = sc.nextInt();
                    inventario.agregarProducto(nombre, cantidad);
                    break;
                case 2:
                    System.out.print("Nombre del producto a vender: ");
                    String nombreVenta = sc.nextLine();
                    System.out.print("Cantidad a vender: ");
                    int cantidadVenta = sc.nextInt();
                    inventario.venderProducto(nombreVenta, cantidadVenta);
                    break;
                case 3:
                    inventario.mostrarInventario();
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 4);

        sc.close();
    }

    
}
