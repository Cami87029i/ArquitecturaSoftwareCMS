/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zoologico;

/**
 *
 * @author usuario
 */
public class PezFactory implements AnimalFactory {
    @Override
    public Animal crearAnimal(String tipo, String nombre, double longitud, double extra1, String extra2) {
        if (tipo.equalsIgnoreCase("pacu")) {
            return new Pacu(nombre, longitud);
        }
         if (tipo.equalsIgnoreCase("sabalo")) {
            return new Sabalo(nombre, longitud);
        }
        return null;
    }
}
