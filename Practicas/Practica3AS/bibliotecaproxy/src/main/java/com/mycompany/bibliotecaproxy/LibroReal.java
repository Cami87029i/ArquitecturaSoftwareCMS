/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy;

/**
 *
 * @author usuario
 */
public class LibroReal implements Libro {
    public String titulo;
    public String autor;
    public int anio;
    public String contenido;
    public LibroReal(String titulo, String autor, int anio, String contenido){
        this.titulo=titulo;
        this.autor=autor;
        this.anio=anio;
        this.contenido=contenido;
    }
    @Override
    public void leer(){
        System.out.println("El libro: " +titulo+ "tiene como autor a: "+autor+ "fue publicado en el anio: " +anio+ ".");
        System.out.println("Contenido: " +contenido);
    }
}
