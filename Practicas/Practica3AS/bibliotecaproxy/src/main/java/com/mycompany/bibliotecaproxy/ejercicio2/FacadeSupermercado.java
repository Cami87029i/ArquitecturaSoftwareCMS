/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy.ejercicio2;

/**
 *
 * @author usuario
 */
public class FacadeSupermercado {
    public void iniciar(){
        Supermercado pos = new Supermercado();
        ProductoSimple yogurt= new ProductoSimple("Yogur griego", 3);
        ProductoSimple huevo= new ProductoSimple("Huevo", 2);
        ProductoSimple cafe= new ProductoSimple("Café", 5);
        ProductoSimple tostadas= new ProductoSimple("Tostadas", 7);
        ProductoSimple jamon= new ProductoSimple("Jamon", 10);
        ProductoSimple servilleta= new ProductoSimple("Servilleta", 10);
        ProductoCompuesto combo = new ProductoCompuesto("Combo Desayuno");
        ProductoCompuesto comboamericano = new ProductoCompuesto("Combo Desayuno Americano");
        ProductoCompuesto supercombo = new ProductoCompuesto("Combo Simple y Americano");
        combo.agregar(yogurt);
        combo.agregar(cafe);
        comboamericano.agregar(huevo);
        comboamericano.agregar(cafe);
        comboamericano.agregar(tostadas);
        comboamericano.agregar(jamon);
        supercombo.agregar(combo);
        supercombo.agregar(comboamericano);
        supercombo.agregar(servilleta);
    }     
}
