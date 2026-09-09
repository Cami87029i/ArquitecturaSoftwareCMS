/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zoologico;

/**
 *
 * @author usuario
 */
public abstract class Aves implements Animal {
    protected String nombre;
    protected double peso;
    protected double tamanoAlas;
    public Aves(String nombre, double peso, double tamanoAlas){
        this.nombre=nombre;
        this.peso=peso;
        this.tamanoAlas=tamanoAlas;
    }
    public abstract void volar();
    public String getNombre(){ 
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public double getPeso(){
        return peso;
    }
    public void setPeso(double peso){
        this.peso=peso;
    }
    public double gettamanoAlas(){ 
        return tamanoAlas;
    }
    public void settamanoAlas(double tamanoAlas){
        this.tamanoAlas=tamanoAlas;
    }
    @Override
    public String toString() {
        return "Ave: [Nombre: " + nombre + ", Peso: " + peso + "kg, Tamaño de Alas: " + tamanoAlas + "m]";
    }
}

