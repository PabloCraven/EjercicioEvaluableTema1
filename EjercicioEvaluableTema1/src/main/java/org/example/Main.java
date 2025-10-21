package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ServicioFiltradoPeliculas servicio = new ServicioFiltradoPeliculas();
        Scanner sc = new Scanner(System.in);

        System.out.println("Filtrado Peliculas:");
        System.out.println("1.- Filtrar por genero");
        System.out.println("2.- Filtrar por director");
        System.out.println("Introduzca una opcion: ");

        int opcion = sc.nextInt();
        if (opcion == 1) {
            System.out.println("Ingresa genero: ");
            String genero = sc.next();
            try {
                servicio.filtrarPorGenero(genero);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }else if (opcion == 2) {
            System.out.println("Ingresa Director: ");
            String director = sc.next();
            try {
                servicio.filtrarPorDirector(director);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }else {
            System.out.println("Opcion invalida");
        }
    }

}