package com.proyecto.maven.libreria;

import com.proyecto.maven.autor.Autor;
import com.proyecto.maven.excepciones.MiExcepcion;
import com.proyecto.maven.libro.Libro;
import com.proyecto.maven.usuario.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Libreria {

    //Atributos
    private List<Libro> libros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private Autor autor;

    public Libreria(){
        //Inicializa
        libros = new ArrayList<>();
        autores = new ArrayList<>();
        usuarios = new ArrayList<>();
    }

    // LIBROS

    //Localizar por ISBN
    public Libro localizaLibroPorIsnb(String isbnBuscar){
        //Localiza por isbn
        return libros.stream()
                .filter(str -> str.getIsbn().equalsIgnoreCase(isbnBuscar))
                .findFirst()
                .orElse(null);
    }

    //Agregar libro
    public void agregarLibro(Libro nuevoLibro) throws MiExcepcion {
        //Busca libro
        Optional<Libro> buscarIsbn = Optional.ofNullable(localizaLibroPorIsnb(nuevoLibro.getIsbn()));
        //Valida si existe
        if (buscarIsbn.isPresent()){
            System.out.println("Libro duplicado: " + buscarIsbn);
        }else{
            //Agrega en libros
            libros.add(nuevoLibro);

            System.out.println("Libro agregado correctamente...");
        }
    }

    //Eliminar libro
    public void eliminarLibro(String isbn) throws MiExcepcion {
        //Busca libro
        Optional<Libro> buscarIsbn = Optional.ofNullable(localizaLibroPorIsnb(isbn));
        //Valida si existe
        if (buscarIsbn.isPresent()) {
            //Libro
            Libro libroEliminar = localizaLibroPorIsnb(isbn);
            //Elimina
            libros.remove(libroEliminar);

            System.out.println("Libro eliminado correctamente...");
        }else{
            System.out.println("No se encontro el libro a eliminar");
        }
    }

    //Actualizar titulo
    public void actualizarTituloLibro(String isbn , String tituloLibro) throws MiExcepcion {
        //Busca libro
        Optional<Libro> buscarIsbn = Optional.ofNullable(localizaLibroPorIsnb(isbn));
        //Valida si existe
        if (buscarIsbn.isPresent()){
            //actualizar
            Libro libroModificar = localizaLibroPorIsnb(isbn);
            libroModificar.setTitulo(tituloLibro);

            System.out.println("Titulo actualizado...");
        }else{
            System.out.println("No se encontro el libro a actualizar");
        }
    }

    //Actualizar año de publicacion
    public void actualizarAnioPublicacionLibro(String isbn , int anioPublicacion) throws MiExcepcion {
        //Busca libro
        Optional<Libro> buscarIsbn = Optional.ofNullable(localizaLibroPorIsnb(isbn));
        //Valida si existe
        if (buscarIsbn.isPresent()){
            //actualizar
            Libro libroModificar = localizaLibroPorIsnb(isbn);
            libroModificar.setAnioPublicacion(anioPublicacion);
            System.out.println("Año de publicacion actualizado...");
        }else{
            System.out.println("No se encontro el libro a actualizar");
        }
    }

    //Mostrar libros
    public void mostrarLibro(){
        System.out.println("\n***Catalogo de libros ***");
        libros.forEach(System.out::println);
    }

    //AUTORES

    //Agregar autor
    public void agregarAutor(Autor nuevoAutor) throws Exception{
        //Busca autor
        Optional<Autor> buscarAutor = Optional.ofNullable(localizarAutor(nuevoAutor.getNombre() , nuevoAutor.getApellido()));
        //Valida si existe
        if (buscarAutor.isPresent()){
            System.out.println("El autor ya existe");
        }else {
            autores.add(nuevoAutor);
            System.out.println("El usuario ha sido registrado correctamente");
        }
    }

    //Localiza autor
    public Autor localizarAutor(String nombre , String apellido){
        //Localiza por isbn
        return autores.stream()
                .filter(str -> str.getNombre().equalsIgnoreCase(nombre) && str.getApellido().equalsIgnoreCase(apellido))
                .findFirst()
                .orElse(null);
    }

    //Eliminar autor
    public void eliminarAutor(String nombre , String apellido){
        //Localiza autor
        Optional<Autor> buscarAutor = Optional.ofNullable(localizarAutor(nombre, apellido));
        //Valida
        if (buscarAutor.isPresent()){
            //Autor
            Autor autorEliminar = localizarAutor(nombre , apellido);
            //Elimina
            autores.remove(autorEliminar);
            System.out.println("El autor ha sido eliminado...");
        }else {
            System.out.println("El autor: " + nombre + " no existe");
        }
    }

    //Actualizar biografia
    public void actualizarActor(String nombre , String apellido , String biografia) throws Exception{
        //Localiza autor
        Optional<Autor> buscarAutor = Optional.ofNullable(localizarAutor(nombre , apellido));
        //Valida
        if (buscarAutor.isPresent()){
            //Actualizar
            Autor autorModificar = localizarAutor(nombre , apellido);
            autorModificar.setBiografia(biografia);
            System.out.println("La biogrfia del autor, ha sido actualizada...");
        }else {
            System.out.println("No existe el autor: " + nombre);
        }
    }

    //Mostrar autores
    public void mostrarAutor(){
        System.out.println("\n*** Catalogo de autores ***");
        autores.forEach(System.out::println);
    }

    //USUARIOS

    //Localizar usuario
    public Usuario localizarUsuario(String email){
        return usuarios.stream()
                .filter(str -> str.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    //Agregar usuario
    public void agregarUsuario(Usuario nuevoUsuario){
        //Lozaliza usuario
        Optional<Usuario> buscarUsuario = Optional.ofNullable(localizarUsuario(nuevoUsuario.getEmail()));
        //Valida
        if (buscarUsuario.isPresent()){
            System.out.println("El usuario: " + nuevoUsuario.getEmail() + " ya existe");
        }else {
            usuarios.add(nuevoUsuario);
            System.out.println("El usuario fue agregado correctamente...");
        }
    }

    //Eliminar
    public void eliminarUsuario(String email){
        //Localiza
        Optional<Usuario> buscarUsuario = Optional.ofNullable(localizarUsuario(email));
        //Valida
        if (buscarUsuario.isPresent()){
            //Usuario
            Usuario usuarioEliminar = localizarUsuario(email);
            //Elimina
            usuarios.remove(usuarioEliminar);
            System.out.println("Usuario eliminado correctamente...");
        }else {
            System.out.println("El usuario no se encontro");
        }

    }

    //Actualiza nombre de usuario
    public void actualizarNombreUsuario(String email, String nombre){
        //Localiza
        Optional<Usuario> buscarUsuario = Optional.ofNullable(localizarUsuario(email));
        //Valida
        if (buscarUsuario.isPresent()){
            //Actualizar
            Usuario usuarioModificar = localizarUsuario(email);
            usuarioModificar.setNombre(nombre);

            System.out.println("El nombre de usuario, ha sido actualizado correctamente...");
        }else {
            System.out.println("No existe el usuario");
        }
    }

    //Actualiza password
    public void actualizarPasswordUsuario(String email, String password){
        //Localiza
        Optional<Usuario> buscarUsuario = Optional.ofNullable(localizarUsuario(email));
        //Valida
        if (buscarUsuario.isPresent()){
            //Actualizar
            Usuario usuarioModificar = localizarUsuario(email);
            usuarioModificar.setPassword(password);

            System.out.println("El password ha sido actualizado correctamente...");
        }else {
            System.out.println("No existe el usuario");
        }
    }

    //Mostrar usuarios
    public void mostrarUsuario(){
        System.out.println("\n*** Catalogo de usuarios ***");
        usuarios.forEach(System.out::println);
    }
}
