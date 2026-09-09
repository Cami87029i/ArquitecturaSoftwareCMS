/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zoologico;

/**
 *
 * @author usuario
 */
public class Jaula {
    private Animal animal;
    private double alto;
    private double ancho;
    private double largo;

    public Jaula(Animal animal, double alto, double ancho, double largo) {
        this.animal = animal;
        this.alto = alto;
        this.ancho = ancho;
        this.largo = largo;
    }

    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }
    public double getAlto() { return alto; }
    public double getAncho() { return ancho; }
    public double getLargo() { return largo; }

    @Override
    public String toString() {
        return "Jaula [Dimensiones: " + alto + "x" + ancho + "x" + largo + "] -> " + animal.toString();
    }
}