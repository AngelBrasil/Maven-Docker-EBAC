package com.proyecto.maven.libro;

import com.proyecto.maven.autor.Autor;
import com.proyecto.maven.excepciones.MiExcepcion;

import java.util.stream.Stream;

public class Libro {
    //Atributos
    private static int contadorLibro;
    private int numeroLibro;
    private String titulo;
    private Autor autor;
    private int anioPublicacion;
    private String isbn;

    public Libro(String titulo, Autor autor , int anioPublicacion , String isbn) throws MiExcepcion {
        //Valida titulo
        Stream<String> tituloStream = Stream.of(titulo);
        if (tituloStream.anyMatch(str -> str == null || str.isEmpty())){
            throw new MiExcepcion("Error en el titulo, no contiene informacion");
        }

        //Valida año de publicacion
        Stream<Integer> anioPublicacionStream = Stream.of(anioPublicacion);
        if (anioPublicacionStream.anyMatch(intValor ->  intValor == null || intValor <= 0)){
            throw new MiExcepcion("Error en el año, no puede ser menor o igual a cero");
        }

        //Valida isbn
        Stream<String> isbnStream = Stream.of(isbn);
        if (isbnStream.anyMatch(str -> str == null || str.isEmpty())){
            throw new MiExcepcion("Error en el isbn, no contiene informacion");
        }

        //Asigna
        this.numeroLibro = ++Libro.contadorLibro;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.isbn = isbn;
    }

    // getter / setter
    public int getNumeroLibro() {
        return numeroLibro;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }
    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }
    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "numeroLibro=" + numeroLibro +
                ", titulo='" + titulo + '\'' +
                ", autor=" + autor +
                ", anioPublicacion=" + anioPublicacion +
                ", isbn='" + isbn + '\'' +
                '}';
    }
}
