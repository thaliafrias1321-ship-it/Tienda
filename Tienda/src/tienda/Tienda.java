/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tienda;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author USUARIO
 */
public class Tienda {

    /*
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
        ArrayList<Producto> listaProductos = new ArrayList<>();
        boolean continuar = true;

        System.out.println("Ingreso de Productos");

        while (continuar) {
            try {
                System.out.print("Ingrese el nombre del producto(o 'fin' para terminar): ");
                String nombre = scanner.nextLine();

                if (nombre.equalsIgnoreCase("fin")) {
                    continuar = false;
                    break;
                }

                System.out.print("Ingrese el precio del producto: ");
                double precio = scanner.nextDouble();
                scanner.nextLine(); 

                if (precio < 0) {
                    System.out.println("El precio no puede ser negativo.");
                    continue;
                }

                listaProductos.add(new Producto(nombre, precio));

            } catch (InputMismatchException e) {
                System.err.println("Error: Debe ingresar un valor numérico para el precio.");
            } catch (Exception e) {
                System.err.println("Ocurrió un error inesperado: " + e.getMessage());
            }
        }

        double total = 0;
        System.out.println("\n Resumen de Compra");
        for (Producto p : listaProductos) {
            System.out.println(p.toString());
            total += p.getPrecio();
        }

        System.out.printf("\nTotal a pagar: $%.2f\n", total);
        System.out.println("Gracias por usar el sistema.");
        scanner.close();
    }
}
    

