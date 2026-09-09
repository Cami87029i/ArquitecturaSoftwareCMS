/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zoologico;

/**
 *
 * @author usuario
 */
public class AveFactory implements AnimalFactory {
    @Override
    public Animal crearAnimal(String tipo, String nombre, double peso, double tamanoAlas, String extra){
        if (tipo.equalsIgnoreCase("loro")) {
            return new Loro(nombre, peso, tamanoAlas);
    }
        if (tipo.equalsIgnoreCase("aguila")) {
            return new Aguila(nombre, peso, tamanoAlas);
    }
        if (tipo.equalsIgnoreCase("condor")) {
            return new Condor(nombre, peso, tamanoAlas);
    }
        return null;
}
}
