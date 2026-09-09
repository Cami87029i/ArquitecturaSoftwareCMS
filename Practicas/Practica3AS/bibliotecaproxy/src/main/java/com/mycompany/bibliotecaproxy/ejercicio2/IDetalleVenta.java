/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy.ejercicio2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author usuario
 */
interface IDetalleVenta {
    double getPrecio();
    String getDescripcion();
    int getCantidad();
}
class ProductoSimple implements IDetalleVenta{
    private String descripcion;
    private double precioUnitario;
    private int cantidad;
    public ProductoSimple(String descripcion, double precioUnitario, int cantidad){
        this.descripcion=descripcion;
        this.precioUnitario=precioUnitario;
        this.cantidad=cantidad;
    }
    @Override
    public double getPrecio(){
        return precioUnitario*cantidad;
    }
    public String getDescripcion(){
        return descripcion;
    }
    public int getCantidad(){
        return cantidad;
    }
}
class ProductoCompuesto implements IDetalleVenta{
    public String descripcion;
    private List<IDetalleVenta> elementos =new ArrayList <>();
    public int cantidad;
    public ProductoCompuesto(String descripcion, int cantidad) {
        this.descripcion = descripcion;
        this.cantidad = cantidad;
    }
    public void agregar(IDetalleVenta item) {
        elementos.add(item);
    }
    @Override
    public double getPrecio(){
        double total=0;
        for (IDetalleVenta item: elementos){
            total+= item.getPrecio();   
        }
        return total*cantidad;
    }
    @Override
    public String getDescripcion() {
        return descripcion + " (Combo)";
    }

    @Override
    public int getCantidad() {
        return cantidad;
    }
}