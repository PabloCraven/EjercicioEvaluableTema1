package org.example;

import java.io.*;
import java.util.*;
import java.io.*;
import java.util.*;

public class ServicioFiltradoPeliculas {
    private String archivo = "peliculas.csv";

    public void filtrarPorGenero(String genero) throws IOException {
        List<Pelicula> peliculas = leerPeliculas();
        List<Pelicula> filtradas = new ArrayList<>();

        for (Pelicula p : peliculas) {
            if (p.getGenero().equalsIgnoreCase(genero)) {
                                             /* tras ingresar el genero de la pelicula que se quiere buscar
                                              * el meto filtrarPorGenero compara que el genero ingresado sea
                                              * igual al genero que hay en el array de peliculas
                                              * donde en el metodo leer peliculas se lee el archivo csv y se comprueba
                                              * linea por linea todos los datos que tiene la lista (id, titulo, director)
                                              */
                filtradas.add(p);
            }
        }

        escribirArchivo(filtradas, genero + ".csv");
        System.out.println("Archivo " + genero + ".csv creado con " + filtradas.size() + " películas");
    }

    public void filtrarPorDirector(String director) throws IOException {
        List<Pelicula> peliculas = leerPeliculas();
        List<Pelicula> filtradas = new ArrayList<>();

        for (Pelicula p : peliculas) {
            if (p.getDirector().equalsIgnoreCase(director)) {       /* tras ingresar el nombre del director que se quiere buscar
                                                                    * el meto filtrarPorDirector compara que el nombre ingresado sea
                                                                    * igual al nombre del director que hay en el array de peliculas
                                                                    * donde en el metodo leer peliculas se lee el archivo csv y se comprueba
                                                                    * linea por linea todos los datos que tiene la lista (id, titulo, director)
                                                                    */
                filtradas.add(p);
            }
        }

        escribirArchivo(filtradas, director + ".csv");
        System.out.println("Archivo " + director + ".csv creado con " + filtradas.size() + " películas");
    }

    private List<Pelicula> leerPeliculas() throws IOException {
        List<Pelicula> lista = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(archivo));

        String linea;
        boolean primeraLinea = true;

        while ((linea = br.readLine()) != null) {
            if (primeraLinea) {
                primeraLinea = false;
                continue;
            }

            String[] datos = linea.split(",");
            if (datos.length >= 5) {
                try {
                    int id = Integer.parseInt(datos[0].trim());
                    String titulo = datos[1].trim();
                    int año = Integer.parseInt(datos[2].trim());
                    String director = datos[3].trim();
                    String genero = datos[4].trim();

                    lista.add(new Pelicula(id, titulo, año, director, genero));
                } catch (NumberFormatException e) {
                    System.out.println("Error en línea: " + linea);
                }
            }
        }
        br.close();
        return lista;
    }

    private void escribirArchivo(List<Pelicula> peliculas, String nombreArchivo) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo));
        bw.write("ID,Título,Año,Director,Género");
        bw.newLine();

        for (Pelicula p : peliculas) {
            bw.write(p.toCSV());
            bw.newLine();
        }
        bw.close();
    }
}