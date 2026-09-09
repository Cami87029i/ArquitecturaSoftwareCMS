/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zoologico;

/**
 *
 * @author usuario
 */
public class Mono extends Mamifero {

    public Mono(String nombre, double temperatura, int numeroDePatas, String color) {
    super(nombre, temperatura, numeroDePatas, color);
    }
    @Override
    public double getTemperatura() {
        return this.temperatura;
    }
    }
   
