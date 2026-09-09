/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zoologico;

/**
 *
 * @author usuario
 */
public class Aguila extends Aves {

    public Aguila(String nombre, double peso, double tamanoAlas) {
        super(nombre, peso, tamanoAlas);
    }
    @Override
    public void volar(){
        System.out.println(nombre + "Está volando");
    }
    }
    
  
