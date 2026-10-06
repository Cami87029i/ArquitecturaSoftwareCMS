/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy.ejercicio2;

/**
 *
 * @author usuario
 */
class ProductoSimple implements IProducto{
    private String descripcion;
    private double precioUnitario;

    public ProductoSimple(String descripcion, double precioUnitario) {
        this.descripcion = descripcion;
        this.precioUnitario = precioUnitario;
    }
    @Override
    public double getPrecio() {
        return precioUnitario;
    }

    @Override
    public String getDescripcion() {
        return descripcion;
    }
}
