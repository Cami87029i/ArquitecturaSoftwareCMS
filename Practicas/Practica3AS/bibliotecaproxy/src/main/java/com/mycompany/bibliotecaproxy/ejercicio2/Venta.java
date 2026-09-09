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
    public List<IDetalleVenta> detalles = new ArrayList<>();
    public Venta(String nombre, String tipodoc, int numdoc){
        this.nombre=nombre;
        this.fecha= new Date();
        this.tipodoc=tipodoc;
        this.numdoc=numdoc;
    }
    public void agregarDetalle(IDetalleVenta detalle){
        detalles.add(detalle);
    }
    public double calcularTotal() {
        double total = 0;
        for (IDetalleVenta detalle : detalles) {
            total += detalle.getPrecio();
        }
        return total;
}
}
