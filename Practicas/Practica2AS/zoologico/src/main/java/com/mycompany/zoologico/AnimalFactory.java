/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zoologico;

/**
 *
 * @author usuario
 */
public interface AnimalFactory {
    Animal crearAnimal(String tipo, String nombre, double p1, double p2, String p3);
}