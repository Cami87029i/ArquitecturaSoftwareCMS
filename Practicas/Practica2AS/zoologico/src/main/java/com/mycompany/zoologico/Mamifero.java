/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zoologico;

/**
 *
 * @author usuario
 */
public abstract class Mamifero implements Animal {
    protected String nombre;
    protected double temperatura;
    protected int numpatas;
    protected String color;
    public Mamifero(String nombre, double tempratura, int numpatas, String color){
        this.nombre=nombre;
        this.temperatura=temperatura;
        this.numpatas=numpatas;
        this.color=color;
    }
    public abstract double getTemperatura();
    public String getNombre(){ 
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public double getTemperatura(double temperatura){
        return temperatura;
    }
    public void setTemperatura(double temperatura){
        this.temperatura=temperatura;
    }
    public int getNumeroPatas(){ 
        return numpatas;
    }
    public void setNumeroPatas(int numpatas){
        this.numpatas=numpatas;
    }
    public String getColor(String color){
        return color;
    }
    public void setColor(String color){
        this.color=color;
    }
    @Override 
    public String toString(){
        return "Mamífero: [Nombre:" + nombre + ", Temperatura: " + temperatura + 
                "C, Numero de patas: " + numpatas + ", Color: " + color + "]";
    }
    
}
