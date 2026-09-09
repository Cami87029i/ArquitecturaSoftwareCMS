/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy;

/**
 *
 * @author usuario
 */
public class Biblioteca {
    public static void main(String [] args){
        Libro milibroProxy = new ProxyLibro("Noches Blancas", "Fiodor Dostoyevski", 1848, "Contenido protegido del libro electrónico...");
        milibroProxy.leer();
    }
}
