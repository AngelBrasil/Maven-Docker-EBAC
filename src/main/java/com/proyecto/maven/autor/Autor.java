package com.proyecto.maven.autor;

import com.proyecto.maven.excepciones.MiExcepcion;
import com.proyecto.maven.libro.Libro;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Autor {
    //Atributos
    private static int contadorAutor;
    private int numeroAutor;
    private String nombre;
    private String apellido;
    private String biografia;
    private List<Libro> librosPublicados = new ArrayList<>();

    public Autor(String nombre, String apellido, String biografia) throws MiExcepcion {
        //Valida nombre
        Stream<String> nombreStream = Stream.of(nombre);
        if (nombreStream.anyMatch(str -> str == null || str.isEmpty())){
            throw new MiExcepcion("Error en el autor, no contiene informacion");
        }

        //Valida apellido
        Stream<String> apellidoStream = Stream.of(apellido);
        if (apellidoStream.anyMatch(str -> str == null || str.isEmpty())){
            throw new MiExcepcion("Error en el apellido, no contiene informacion");
        }

        //Valida biografia
        Stream<String> biografiaStream = Stream.of(biografia);
        if (biografiaStream.anyMatch(str -> str == null || str.isEmpty())){
            throw new MiExcepcion("Error en la biografia, no contiene informacion");
        }

        //Asigna
        this.numeroAutor = ++Autor.contadorAutor;
        this.nombre = nombre;
        this.apellido = apellido;
        this.biografia = biografia;
    }

    //getter / setter
    public int getNumeroAutor() {
        return numeroAutor;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getBiografia() {
        return biografia;
    }
    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public List<Libro> getLibrosPublicados() {
        return librosPublicados;
    }

    //Agrega libro publicado
    public void agregarLibroPublicado(String isbn , Libro nuevoLibro){
        //Busca libro
        Optional<Libro> buscarIsbn = Optional.ofNullable(localizaLibroPorIsnb(isbn));
        //Valida si existe
        if (buscarIsbn.isPresent()){
            System.out.println("Libro duplicado: " + buscarIsbn);
        }else{
            librosPublicados.add(nuevoLibro);
        }
    }
    public Libro localizaLibroPorIsnb(String isbnBuscar){
        //Localiza por isbn
        return librosPublicados.stream()
                .filter(str -> str.getIsbn().equals(isbnBuscar))
                .findFirst()
                .orElse(null);
    }

    @Override
    public String toString() {
        return "Autor{" +
                "numeroAutor=" + numeroAutor +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", biografia='" + biografia + '\'' +
                ", librosPublicados=" + librosPublicados +
                '}';
    }
}
