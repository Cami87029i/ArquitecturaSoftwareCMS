/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoinvestigacion;

/**
 *
 * @author usuario
 */
public class Proyecto {
    String codigo;
    String titulo;
    String investigadoresponsable;
    String convocatoria;
    double presupuestoMax;

    public Proyecto(String codigo, String titulo, String investigadoresponsable, String convocatoria, double presupuestoMax) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.investigadoresponsable = investigadoresponsable;
        this.convocatoria = convocatoria;
        this.presupuestoMax = presupuestoMax;
    }
    
}
