/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy.ejercicio2;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author usuario
 */
public class Venta {
    public String nombre;
    public Date fecha;
    public String tipodoc;
    public int numdoc;
    public List<DetalleVenta> detalles = new ArrayList<>();
    public Venta(String nombre, String tipodoc, int numdoc){
        this.nombre=nombre;
        this.fecha= new Date();
        this.tipodoc=tipodoc;
        this.numdoc=numdoc;
    }
    public void agregarDetalle(IProducto producto, int cantidad){
        detalles.add(new DetalleVenta (producto, cantidad));
    }
    public double calcularTotal() {
        double total = 0;
        for (DetalleVenta detalle : detalles) {
            total += detalle.getPrecioDetalle();
        }
        return total;
}
}
