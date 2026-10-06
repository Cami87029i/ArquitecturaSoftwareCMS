/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoinvestigacion;

/**
 *
 * @author usuario
 */
public class Actividad implements ElementoProyecto{
    String nombre;
    String responsable;
    int duraciondias;
    double costo;
    double porcentaje;

    public Actividad(String nombre, String responsable, int duraciondias, double costo, double porcentaje) {
        this.nombre = nombre;
        this.responsable = responsable;
        this.duraciondias = duraciondias;
        this.costo = costo;
        this.porcentaje = porcentaje;
    }
    

    @Override
    public String getNombre() {
        return this.nombre=nombre;
    }

    @Override
    public double getCosto() {
        return this.costo=costo;
    }

    @Override
    public int getDuracionDias() {
       return this.duraciondias=duraciondias;
    }

    @Override
    public int mostrarnivel() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
