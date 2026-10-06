/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy.ejercicio2;

import java.util.ArrayList;

/**
 *
 * @author usuario
 */
public class ProductoCompuesto implements IProducto {
   public String descripcion;
   private ArrayList<IProducto> elementos = new ArrayList <>();

    public ProductoCompuesto(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public double getPrecio() {
        double total= 0;
        for(IProducto item: elementos){
            total+= item.getPrecio();
        }
        return total;
    }

    @Override
    public String getDescripcion() {
        return descripcion;
   
    }
public void agregar(IProducto producto){
    elementos.add(producto);
}
}
