/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zoologico;

import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Menu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Zoologico zoo = new Zoologico("Zoo Municipal", "Av. Principal", "44445555");
        
        int opcion;
        do {
            System.out.println("\n====== MENÚ ZOOLÓGICO ======");
            System.out.println("1. Añadir mamífero");
            System.out.println("2. Añadir ave");
            System.out.println("3. Añadir pez");
            System.out.println("4. Mostrar mamíferos");
            System.out.println("5. Mostrar aves");
            System.out.println("6. Mostrar peces");
            System.out.println("7. Mostrar información del zoológico");
            System.out.println("8. Salir");
            System.out.print("Elija una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese tipo de mamífero (ej. leon): ");
                    String tipoM = scanner.nextLine();
                    System.out.print("Nombre del animal: ");
                    String nomM = scanner.nextLine();
                    System.out.print("Temperatura corporal: ");
                    double temp = scanner.nextDouble();
                    System.out.print("Número de patas: ");
                    int patas = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Color: ");
                    String color = scanner.nextLine();

                    AnimalFactory fabM = new MamiferoFactory();
                    Animal animalM = fabM.crearAnimal(tipoM, nomM, temp, patas, color);

                    if (animalM != null) {
                        System.out.print("Alto de la jaula: "); double alto = scanner.nextDouble();
                        System.out.print("Ancho de la jaula: "); double ancho = scanner.nextDouble();
                        System.out.print("Largo de la jaula: "); double largo = scanner.nextDouble();
                        zoo.agregarJaula(new Jaula(animalM, alto, ancho, largo));
                    } else {
                        System.out.println("Mamífero no reconocido.");
                    }
                    break;

                case 2:
                    System.out.print("Ingrese tipo de ave (ej. loro): ");
                    String tipoA = scanner.nextLine();
                    System.out.print("Nombre del animal: ");
                    String nomA = scanner.nextLine();
                    System.out.print("Peso (kg): ");
                    double peso = scanner.nextDouble();
                    System.out.print("Tamaño de alas (m): ");
                    double alas = scanner.nextDouble();

                    AnimalFactory fabA = new AveFactory();
                    Animal animalA = fabA.crearAnimal(tipoA, nomA, peso, alas, "");

                    if (animalA != null) {
                        System.out.print("Alto de la jaula: "); double alto = scanner.nextDouble();
                        System.out.print("Ancho de la jaula: "); double ancho = scanner.nextDouble();
                        System.out.print("Largo de la jaula: "); double largo = scanner.nextDouble();
                        zoo.agregarJaula(new Jaula(animalA, alto, ancho, largo));
                    } else {
                        System.out.println("Ave no reconocida.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese tipo de pez (ej. pacu): ");
                    String tipoP = scanner.nextLine();
                    System.out.print("Nombre del animal: ");
                    String nomP = scanner.nextLine();
                    System.out.print("Longitud (cm): ");
                    double longitud = scanner.nextDouble();

                    AnimalFactory fabP = new PezFactory();
                    Animal animalP = fabP.crearAnimal(tipoP, nomP, longitud, 0, "");

                    if (animalP != null) {
                        System.out.print("Alto de la jaula: "); double alto = scanner.nextDouble();
                        System.out.print("Ancho de la jaula: "); double ancho = scanner.nextDouble();
                        System.out.print("Largo de la jaula: "); double largo = scanner.nextDouble();
                        zoo.agregarJaula(new Jaula(animalP, alto, ancho, largo));
                    } else {
                        System.out.println("Pez no reconocido.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- LISTA DE MAMÍFEROS ---");
                    zoo.mostrarMamiferos();
                    break;

                case 5:
                    System.out.println("\n--- LISTA DE AVES ---");
                    zoo.mostrarAves();
                    break;

                case 6:
                    System.out.println("\n--- LISTA DE PECES ---");
                    zoo.mostrarPeces();
                    break;

                case 7:
                    zoo.mostrarInformacion();
                    break;

                case 8:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 8);
        
        scanner.close();
    }
}

