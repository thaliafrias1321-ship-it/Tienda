/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tienda;

/**
 *
 * @author USUARIO
 */
class Producto {
    
    private String nombre;
    private double precio;

    public Producto() {
        this.nombre = "Sin nombre";
        this.precio = 0.0;
    }

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public double calcularPrecioFinal() {
        return this.precio;
    }

    public double calcularPrecioFinal(double porcentajeDescuento) {
        return this.precio - (this.precio * (porcentajeDescuento / 100));
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return "Producto: " + nombre + " | Precio: $" + precio;
    }
    
}
