/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy.ejercicio2;

/**
 *
 * @author usuario
 */
public class Supermercado {
    private Venta ventanueva;
    public void iniciarVenta(String nombrecli, String tipodoc, int numdoc){
        ventanueva = new Venta(nombrecli, tipodoc, numdoc);   
    }
    public void agregarProductoSimple(String nombre, double precio, int cantidad) {
        ProductoSimple producto = new ProductoSimple(nombre, precio, cantidad);
        ventanueva.agregarDetalle(producto);
    }

    public void agregarProductoCompuesto(ProductoCompuesto combo) {
        ventanueva.agregarDetalle(combo);
    }

    public void finalizarVentaYPagar(String tipoPago) {
        System.out.println("\n--- DETALLE DE LA VENTA ---");
        System.out.println("Cliente: " + ventanueva.nombre);
        System.out.println("Fecha: " + ventanueva.fecha);
        System.out.println("Documento: " + ventanueva.tipodoc + " - " + ventanueva.numdoc);
        System.out.println("----------------------------------------");
        
        for (IDetalleVenta item : ventanueva.detalles) {
            System.out.println("- " + item.getDescripcion() + " | Cant: " + item.getCantidad() + " | Subtotal: $" + item.getPrecio());
        }
        
        double total = ventanueva.calcularTotal();
        System.out.println("----------------------------------------");
        System.out.println("TOTAL A COBRAR: $" + total);

    }

    void agregarSimple(String yogur_griego, int i, int i0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
    