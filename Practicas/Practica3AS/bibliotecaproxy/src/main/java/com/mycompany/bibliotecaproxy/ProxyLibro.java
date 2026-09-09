/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy;

/**
 *
 * @author usuario
 */
public class ProxyLibro implements Libro{
    private LibroReal libroReal;
    private String titulo;
    private String autor;
    private int anio;
    private String contenido;
    public ProxyLibro(String titulo, String autor, int anio, String contenido){
        this.titulo=titulo;
        this.autor=autor;
        this.anio=anio;
        this.contenido=contenido;
    }
    @Override
    public void leer(){
        System.out.println("Verificando permisos...");
        if (this.libroReal == null){
            this.libroReal= new LibroReal(titulo, autor, anio, contenido);
        }
        this.libroReal.leer();
    }
}
