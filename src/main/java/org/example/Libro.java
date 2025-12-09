package org.example;

public class Libro {

        // Representa un libro físico en la biblioteca
        private String isbn;
        private String titulo;
        private String autor;
        private int anioPublicacion;
        private int totales; //Pongo totales en todos los sitios donde ponía ejemplaresTotales.
        private int ejemplaresDisponibles;

        public Libro(String isbn, String titulo, String autor, int anioPublicacion, int totales) { //Quito el <List>.
            this.isbn = isbn;
            this.titulo = titulo;
            this.autor = autor;
            this.anioPublicacion = anioPublicacion; // <- escribí bien la variable
            this.totales = totales;
        }

        public String getIsbn() {
            return isbn; //Añado ";" despues del return.
        }

        public String getTitulo() { //Pongo String en vez de int.
            return titulo;
        }

        private String getAutor() { // Pongo String en vez de boolean.
            return autor;
        }

        public int getAnioPublicacion() { //Cambio void por int.
            return anioPublicacion;
        }

        public int getEjemplaresTotales() {
            return totales;
        }

        public int getEjemplaresDisponibles() {
            return ejemplaresDisponibles;
        }


        public boolean estaDisponible() {
            return ejemplaresDisponibles >= 0;
        }

        public void prestarEjemplar() {
            ejemplaresDisponibles--;
        }

        public void devolver() {
            ejemplaresDisponibles = ejemplaresDisponibles + 1;
        }

        @Override
        public String toString() {
            return "Libro{" +
                    "isbn='" + isbn + '\'' +
                    ", titulo='" + titulo + '\'' +
                    ", autor='" + autor + '\'' +
                    ", anioPublicacion=" + anioPublicacion +
                    ", ejemplaresTotales=" + totales +
                    ", ejemplaresDisponibles=" + ejemplaresDisponibles +
                    '}';// Añado un ";" al final.
        }
    }
