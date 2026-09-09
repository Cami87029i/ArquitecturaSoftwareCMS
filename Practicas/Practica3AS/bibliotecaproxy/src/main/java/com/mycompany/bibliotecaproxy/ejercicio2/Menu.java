/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy.ejercicio2;

/**
 *
 * @author usuario
 */
public class Menu {
    public static void main(String [] args){
        Supermercado pos = new Supermercado();
        pos.iniciarVenta("Karina Torrez", "CI", 12345678);
        pos.agregarSimple("Yogur griego", 9, 3);
        ProductoCompuesto combo = new ProductoCompuesto("Combo Desayuno", 1);
        combo.agregar(new ProductoSimple("Leche Deslactosada", 11.5, 1));
        combo.agregar(new ProductoSimple("Avena", 11, 1));
        pos.agregarProductoCompuesto(combo);
        pos.finalizarVentaYPagar("transferencia");
    }
}
