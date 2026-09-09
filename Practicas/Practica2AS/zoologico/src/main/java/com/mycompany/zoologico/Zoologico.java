package com.mycompany.zoologico;
import java.util.ArrayList; 

public class Zoologico {
    private String nombre;
    private String direccion;
    private String telefono;
    private ArrayList<Jaula> listaJaulas; 

    public Zoologico(String nombre, String direccion, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.listaJaulas = new ArrayList<>(); 
    }

    public void agregarJaula(Jaula jaula) {
        listaJaulas.add(jaula); 
        System.out.println("Jaula nueva añadida");
    }

    public void mostrarMamiferos() {
        boolean hay = false;
        for (Jaula j : listaJaulas) { 
            if (j.getAnimal() instanceof Mamifero) {
                System.out.println(j);
                hay = true;
            }
        }
        if (!hay) System.out.println("No hay mamíferos registrados.");
    }

    public void mostrarAves() {
        boolean hay = false;
        for (Jaula j : listaJaulas) {
            if (j.getAnimal() instanceof Aves) { 
                System.out.println(j);
                hay = true;
            }
        }
        if (!hay) System.out.println("No hay aves registradas.");
    }

    public void mostrarPeces() {
        boolean hay = false;
        for (Jaula j : listaJaulas) {
            if (j.getAnimal() instanceof Peces) {
                System.out.println(j);
                hay = true;
            }
        }
        if (!hay) System.out.println("No hay peces registrados.");
    }

    public void mostrarInformacion() {
        System.out.println("\n--- INFORMACIÓN DEL ZOOLÓGICO ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Dirección: " + direccion);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Total de Jaulas Ocupadas: " + listaJaulas.size());
        
        for (int i = 0; i < listaJaulas.size(); i++) {
            System.out.println((i + 1) + ". " + listaJaulas.get(i)); 
        }
    }
}