package org.example;

public class Pelicula {
        private int id;
        private String titulo;
        private int año;
        private String director;
        private String genero;

        public Pelicula(int id, String titulo, int año, String director, String genero) {
            this.id = id;
            this.titulo = titulo;
            this.año = año;
            this.director = director;
            this.genero = genero;
        }

        public int getId() {
            return id;
        }
        public String getTitulo() {
            return titulo;
        }
        public int getAño() {
            return año;
        }
        public String getDirector() {
            return director;
        }
        public String getGenero() {
            return genero;
        }

        public String toCSV() {
            return id + "," + titulo + "," + año + "," + director + "," + genero;
        }

    }