package com.proyecto.maven.usuario;

import com.proyecto.maven.excepciones.MiExcepcion;
import com.proyecto.maven.libro.Libro;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Usuario {
    //Atributos
    private static int contadorUsuario;
    private int numeroUsuario;
    private String nombre;
    private String email;
    private String password;
    private List<Libro> librosPrestados = new ArrayList<>();

    public Usuario(String nombre , String email, String password) throws MiExcepcion {
        //Valida nombre
        Stream<String> nombreStream = Stream.of(nombre);
        if (nombreStream.anyMatch(str -> str == null || str.isEmpty())){
            throw new MiExcepcion("Error en el nombre del usuario, no contiene informacion");
        }

        //Valida email
        Stream<String> emailStream = Stream.of(email);
        if (emailStream.anyMatch(str -> str == null || str.isEmpty())){
            throw new MiExcepcion("Error en el email, no contiene informacion");
        }

        //Valida password
        Stream<String> passwordStream = Stream.of(password);
        if (passwordStream.anyMatch(str -> str == null || str.isEmpty())){
            throw new MiExcepcion("Error en el password, no contiene informacion");
        }

        //Asigna
        this.numeroUsuario = ++Usuario.contadorUsuario;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
    }

    //getter / setter
    public int getNumeroUsuario() {
        return numeroUsuario;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public List<Libro> getLibrosPrestados() {
        return librosPrestados;
    }

    //Agrega libro publicado
    public void agregarLibroPublicado(String isbn , Libro nuevoLibro){
        //Busca libro
        Optional<Libro> buscarIsbn = Optional.ofNullable(localizaLibroPorIsnb(isbn));
        //Valida si existe
        if (buscarIsbn.isPresent()){
            System.out.println("Libro duplicado: " + buscarIsbn);
        }else{
            librosPrestados.add(nuevoLibro);
        }
    }

    public Libro localizaLibroPorIsnb(String isbnBuscar){
        //Localiza por isbn
        return librosPrestados.stream()
                .filter(str -> str.getIsbn().equals(isbnBuscar))
                .findFirst()
                .orElse(null);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "numeroUsuario=" + numeroUsuario +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", librosPrestados=" + librosPrestados +
                '}';
    }
}
