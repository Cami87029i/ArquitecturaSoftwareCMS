/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zoologico;

/**
 *
 * @author usuario
 */
public class MamiferoFactory implements AnimalFactory{
    @Override
    public Animal crearAnimal(String tipo, String nombre, double temperatura, double patasOpcional, String color) {
        if (tipo.equalsIgnoreCase("leon")) {
            return new Leon(nombre, temperatura, (int)patasOpcional, color);
        }
        if(tipo.equalsIgnoreCase("oso")){
            return new Oso(nombre, temperatura, (int)patasOpcional, color);
        }
        if(tipo.equalsIgnoreCase("mono")){
            return new Mono(nombre, temperatura, (int)patasOpcional, color);
        }
        return null;
}
}    
