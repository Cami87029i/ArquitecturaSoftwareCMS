/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zoologico;

/**
 *
 * @author usuario
 */
public abstract class Peces implements Animal {
    protected String nombre;
    protected double longitud;
    public Peces(String nombre, double longitud){
        this.nombre=nombre;
        this.longitud=longitud;
    }
    public abstract void nadar();
    public String getNombre(){ 
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public double getLongitud(double longitud){
        return longitud;
    }
    public void setLongitud(double longitud){
        this.longitud=longitud;
    }
    @Override 
    public String toString(){
        return "Pez: [Nombre:" + nombre + ", Longitud " + longitud + "cm]";
    }
}
