/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy.ejercicio2;

/**
 *
 * @author usuario
 */
public class DetalleVenta {
    IProducto producto;
    int cantidad;
    double iva;

    public DetalleVenta(IProducto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.iva = producto.getPrecio()*cantidad*0.13;
    }
    public double getPrecioDetalle(){
        double precioneto=this.producto.getPrecio()*cantidad;
        return precioneto;
    }
}
