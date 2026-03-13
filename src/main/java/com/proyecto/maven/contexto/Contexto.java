package com.proyecto.maven.contexto;

import com.proyecto.maven.autor.Autor;
import com.proyecto.maven.excepciones.MiExcepcion;
import com.proyecto.maven.funciones.Funciones;
import com.proyecto.maven.libreria.Libreria;
import com.proyecto.maven.libro.Libro;
import com.proyecto.maven.usuario.Usuario;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Contexto {

    //Atributos
    private static Scanner obtenerDatosDeConsola = new Scanner(System.in);
    private static Libreria libreria = new Libreria();
    private static final String EMAIL_FORMATO = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

    public static void main(String[] args) throws Exception {
        //Menu
        menuPrincipal();
    }

    //Menu principal
    public static void menuPrincipal() throws Exception {
        //Variable de salida
        boolean salirMenuPrincipal = false;

        //Menu
        while (!salirMenuPrincipal){
            System.out.print("""
                    \n*** Bienvenido la librería MEXICO ***
                    1.- Libros
                    2.- Autores
                    3.- Usuarios
                    4.- Salir de biblioteca
                    Ingrese una opción ( 1 - 4 ):\s""");

            //Inicializa variable del menú
            int opcionMenuPrincipal = 0;
            try {
                //Obtiene valor del menú principal
                opcionMenuPrincipal = Integer.parseInt(obtenerDatosDeConsola.nextLine());
            }
            catch (NumberFormatException e){
                System.out.println("<< El valor ingresado no es un valor númerico >> " + e.getMessage());
            }
            //Valida opciones
            switch (opcionMenuPrincipal){
                //Menú de libros
                case 1:
                    menuLibros();
                    break;
                //Menu de autores
                case 2:
                    menuAutores();
                    break;
                //Menú de usuarios
                case 3:
                    menuUsuarios();
                    break;
                //Salir
                case 4:
                    System.out.println("Hasta luego...");
                    salirMenuPrincipal = true;
                    break;
                default:
                    System.out.println("<< Valor incorrecto, intente nuevamente >>");
            }
        }

    }

    //Obtener año por consola
    public static Integer obtenerAnioPublicacionConsola(){
        //Obtiene valor año de publicacion
        boolean anioValido = false;
        int anioPublicacion = 0;
        Scanner obtenerDatosDeConsola = new Scanner(System.in);
        do {
            System.out.print("Agregue el año de publicación: ");
            //Inicializa
            try {
                anioPublicacion = Integer.parseInt(obtenerDatosDeConsola.nextLine());
                //Valida longitud año
                String anioPublicacionString = Integer.toString(anioPublicacion);
                if (anioPublicacionString.length() == 4){
                    anioValido = true;
                }
                else {
                    System.out.println("Error en el año de publicación, longitud incorrecta");
                }
            } catch (Exception e) {
                System.out.println("El año de publicación, no es un dato númerico");
            }
        }while (!anioValido);
        return anioPublicacion;
    }

    //Obtener email por consola
    public static String obtenerStringEmailConsola(){
        //Obtiene valor año de publicacion
        boolean emailValido = false;
        String emailUsuario;
        Scanner obtenerDatosDeConsola = new Scanner(System.in);
        do {
            System.out.print("Agregue el correo: ");

            emailUsuario = obtenerDatosDeConsola.nextLine();

            //Valida formato
            boolean correoValido = emailEsValido(emailUsuario);
            if (correoValido){
                emailValido = true;
            }
            else {
                System.out.println("Error el correo n oes valido");
            }
        }while (!emailValido);
        return emailUsuario;
    }

    //Formato de correo valido
    public static boolean emailEsValido(String email) {
        Pattern pattern = Pattern.compile(EMAIL_FORMATO);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    //LIBROS
    //Menu libros
    public static void menuLibros() throws MiExcepcion {
        //Menu
        boolean salirMenuLibros = false;
        while (!salirMenuLibros){
            System.out.print("""
                    \n*** Menu Libros ***
                    1.- Agregar
                    2.- Eliminar
                    3.- Modificar
                    4.- Mostrar
                    5.- Salir de abc libros
                    Ingrese una opción ( 1 - 5 ):\s""");

            int opcionMenuLibros = 0;
            try {
                opcionMenuLibros = Integer.parseInt(obtenerDatosDeConsola.nextLine());
            } catch (NumberFormatException e) {
                // La cadena no es un entero válido
                System.out.println("<< No es un entero válido >>");
            }
            switch (opcionMenuLibros){
                case 1:
                    altaLibro();
                    break;
                case 2:
                    bajaLibro();
                    break;
                case 3:
                    menuActualizarLibro();
                    break;
                case 4:
                    libreria.mostrarLibro();
                    break;
                case 5:
                    System.out.println("Regresar a menu anterior");
                    salirMenuLibros = true;
                    break;
                default:
                    System.out.println("<< Valor incorrecto, intente nuevamente >>");
            }
        }
    }

    //Crear libro
    public static void altaLibro() throws MiExcepcion {
        //Instancia
        Funciones funciones = new Funciones();

        //Informacion del libro
        System.out.println("\n*** Alta de libros ***");

        //Obtiene titulo
        String tituloLibroConsola = funciones.obtenerStringConsola("Ingrese el título del libro: " , "Error en el titulo, no contiene información");

        //Obtiene año de publicacion
        int anioPublicacionConsola = obtenerAnioPublicacionConsola();

        //Obtiene ISBN
        String isbnLibroConsola = funciones.obtenerStringConsola("Ingrese el ISBN: " , "Error en el ISBN, no contiene informacion");

        //Informacion del autor

        //Obtiene nombre del autor
        String nombreAutorConsola = funciones.obtenerStringConsola("Ingrese el nombre del autor: " , "Error en el nombre del auto, no contiene información");

        //Obtiene apellido
        String apellidoConsola = funciones.obtenerStringConsola("Ingrese el apellido: " , "Error en el apellido, no contiene información");

        //Obtiene biografia
        String biografiaConsola = funciones.obtenerStringConsola("Ingrese alguna biografia del autor: " , "Error en la biografia, no contiene información");

        //Crea autor
        Autor nuevoAutor = new Autor(nombreAutorConsola , apellidoConsola , biografiaConsola);

        //Crea libro
        Libro nuevoLibro = new Libro(tituloLibroConsola, nuevoAutor, anioPublicacionConsola ,isbnLibroConsola);

        //Agregar libro
        libreria.agregarLibro(nuevoLibro);
    }

    //Baja libro
    public static void bajaLibro() throws MiExcepcion {
        System.out.println("\n*** Baja de libros ***");

        //Muestra libros
        libreria.mostrarLibro();

        //Instancia
        Funciones funciones = new Funciones();

        //Obtiene ISBN
        String isbnLibroConsola = funciones.obtenerStringConsola("Ingrese el ISBN: " , "Error en el ISBN, no contiene informacion");

        //Elimina
        libreria.eliminarLibro(isbnLibroConsola);

    }

    //Menu actualizar libro
    public static void menuActualizarLibro() throws MiExcepcion {
        //Menu
        boolean salirMenuActualizarLibro = false;
        while (!salirMenuActualizarLibro){
            System.out.print("""
                    \n*** Actualizar libro ***
                    1.- Titulo
                    2.- Año de publicacion
                    3.- Salir de actualización de usuario
                    Ingrese una opción ( 1 - 3 ):\s""");

            int opcionMenuActualizarLibro = 0;
            try {
                opcionMenuActualizarLibro = Integer.parseInt(obtenerDatosDeConsola.nextLine());
            } catch (NumberFormatException e) {
                // La cadena no es un entero válido
                System.out.println("<< No es un entero válido >>");
            }
            switch (opcionMenuActualizarLibro){
                case 1:
                    modificaTituloLibro();
                    break;
                case 2:
                    modificarAnioPublicacionLibro();
                    break;
                case 3:
                    salirMenuActualizarLibro = true;
                    break;
                default:
                    System.out.println("<< Valor incorrecto, intente nuevamente >>");
            }
        }
    }

    //Actualizar titulo libro
    public static void modificaTituloLibro() throws MiExcepcion {
        System.out.println("\n*** Modificar por titulo ***");

        //Instancia
        Funciones funciones = new Funciones();

        //Obtiene ISBN
        String isbnLibroConsola = funciones.obtenerStringConsola("Ingrese el ISBN: " , "Error en el ISBN, no contiene informacion");

        //Obtiene titulo
        String tituloLibroConsola = funciones.obtenerStringConsola("Ingresa el titulo: " , "Error en el titulo, no contiene informacion");

        //Modifica
        libreria.actualizarTituloLibro(isbnLibroConsola , tituloLibroConsola);
    }

    //Actualiza año de publicacion
    public static void modificarAnioPublicacionLibro() throws MiExcepcion {
        System.out.println("\n*** Modificar por año de publicacion ***");

        //Instancia
        Funciones funciones = new Funciones();

        //Obtiene ISBN
        String isbnLibroConsola = funciones.obtenerStringConsola("Ingrese el ISBN: " , "Error en el ISBN, no contiene informacion");

        //Obtiene año de publicacion
        int anioPublicacionConsola = obtenerAnioPublicacionConsola();

        //Modifica
        libreria.actualizarAnioPublicacionLibro(isbnLibroConsola , anioPublicacionConsola);
    }

    //AUTORES
    //Menu autores
    public static void menuAutores() throws Exception
    {
        //Menu
        boolean salirMenuAutores = false;
        while (!salirMenuAutores){
            System.out.print("""
                    \n*** Menu Autores ***
                    1.- Agregar
                    2.- Eliminar
                    3.- Modificar
                    4.- Mostrar
                    5.- Salir de abc autores
                    Ingrese una opción ( 1 - 5 ):\s""");

            int opcionMenuAutores = 0;
            try {
                opcionMenuAutores = Integer.parseInt(obtenerDatosDeConsola.nextLine());
            } catch (NumberFormatException e) {
                // La cadena no es un entero válido
                System.out.println("<< No es un entero válido >>");
            }
            switch (opcionMenuAutores){
                case 1:
                    altaAutor();
                    break;
                case 2:
                    bajaAutor();
                    break;
                case 3:
                    modificaBiografiaAutor();
                    break;
                case 4:
                    libreria.mostrarAutor();
                    break;
                case 5:
                    System.out.println("Regresar a menu anterior");
                    salirMenuAutores = true;
                    break;
                default:
                    System.out.println("<< Valor incorrecto, intente nuevamente >>");
            }
        }
    }

    //Crear autor
    public static void altaAutor() throws Exception {
        //Instancia
        Funciones funciones = new Funciones();

        //Informacion del autor
        System.out.println("\n*** Alta de autores ***");

        //Obtiene nombre del autor
        String nombreAutorConsola = funciones.obtenerStringConsola("Ingrese el nombre del autor: " , "Error en el nombre del auto, no contiene información");

        //Obtiene apellido
        String apellidoConsola = funciones.obtenerStringConsola("Ingrese el apellido: " , "Error en el apellido, no contiene información");

        //Obtiene biografia
        String biografiaConsola = funciones.obtenerStringConsola("Ingrese alguna biografia del autor: " , "Error en la biografia, no contiene información");

        //Crea autor
        Autor nuevoAutor = new Autor(nombreAutorConsola , apellidoConsola , biografiaConsola);

        //Agrega autor
        libreria.agregarAutor(nuevoAutor);
    }

    //Actualizar biografia autor
    public static void modificaBiografiaAutor() throws Exception {
        System.out.println("\n*** Modificar biogafia ***");

        //Instancia
        Funciones funciones = new Funciones();

        //Obtiene nombre autor
        String nombreAutor = funciones.obtenerStringConsola("Ingrese el nombre del autor: " , "Error en el nombe del autor, no contiene información");

        //Obtiene apellido
        String apellidoAutor = funciones.obtenerStringConsola("Ingrese el apellido: " , "Error en el apellido, no contiene información");

        //Obtiene biografia
        String biografiaAutorConsola = funciones.obtenerStringConsola("Ingrese la biografia: " , "Error en la biografia, no contiene información");

        //Modifica
        libreria.actualizarActor(nombreAutor , apellidoAutor , biografiaAutorConsola);
    }

    //Baja autor
    public static void bajaAutor(){
        System.out.println("\n*** Baja autor ***");

        //Muestra autores
        libreria.mostrarAutor();

        //Instancia
        Funciones funciones = new Funciones();

        //Obtiene nombre
        String nombreAutor = funciones.obtenerStringConsola("Ingrese el nombre del autor: " , "Error en el nombre del autor, no contiene información");

        //Obtiene apellido
        String apellido = funciones.obtenerStringConsola("Ingrese el apellido: " , "Error en el apellido, no contiene información");

        //Elimina
        libreria.eliminarAutor(nombreAutor , apellido);

    }

    //USUARIOS
    //Menu usuarios
    public static void menuUsuarios() throws MiExcepcion {
        //Menu
        boolean salirMenuUsuarios = false;
        while (!salirMenuUsuarios){
            System.out.print("""
                    \n*** Menu Usuarios ***
                    1.- Agregar
                    2.- Eliminar
                    3.- Modificar
                    4.- Mostrar
                    5.- Salir de abc usuarios
                    Ingrese una opción ( 1 - 5 ):\s""");

            int opcionMenuUsuarios = 0;
            try {
                opcionMenuUsuarios = Integer.parseInt(obtenerDatosDeConsola.nextLine());
            } catch (NumberFormatException e) {
                // La cadena no es un entero válido
                System.out.println("<< No es un entero válido >>");
            }
            switch (opcionMenuUsuarios){
                case 1:
                    altaUsuario();
                    break;
                case 2:
                    bajaUsuario();
                    break;
                case 3:
                    menuActualizarUsuario();
                    break;
                case 4:
                    libreria.mostrarUsuario();
                    break;
                case 5:
                    System.out.println("Regresar a menu anterior");
                    salirMenuUsuarios = true;
                    break;
                default:
                    System.out.println("<< Valor incorrecto, intente nuevamente >>");
            }
        }
    }

    //Crea usuario
    public static void altaUsuario() throws MiExcepcion {
        //Instancia
        Funciones funciones = new Funciones();

        //Informacion del usuario
        System.out.println("\n*** Alta de usuarios ***");

        //Obtiene nombre de usuario
        String nombreUsuario = funciones.obtenerStringConsola("Ingresa el nombre del usuario: " , "Error en el nombre del usuario, no contiene información");

        //Obtiene email
        String email = obtenerStringEmailConsola();

        //Obtiene password
        String password = funciones.obtenerStringConsola("Ingrese el password: " , "Error en el password, no contiene información");

        //Crea usuario
        Usuario nuevoUsuario = new Usuario(nombreUsuario , email , password);

        //Agregar libro
        libreria.agregarUsuario(nuevoUsuario);

    }

    //Menu actualizar usuario
    public static void menuActualizarUsuario() throws MiExcepcion {
        //Menu
        boolean salirMenuActualizarUsuario = false;
        while (!salirMenuActualizarUsuario){
            System.out.print("""
                    \n*** Actualizar usuario ***
                    1.- Nombre de usuario
                    2.- Password
                    3.- Salir de actualizacion de usuario
                    Ingrese una opción ( 1 - 3 ):\s""");

            int opcionMenuActualizarUsuario = 0;
            try {
                opcionMenuActualizarUsuario = Integer.parseInt(obtenerDatosDeConsola.nextLine());
            } catch (NumberFormatException e) {
                // La cadena no es un entero válido
                System.out.println("<< No es un entero válido >>");
            }
            switch (opcionMenuActualizarUsuario){
                case 1:
                    modificaNombreUsuario();
                    break;
                case 2:
                    modificarPasswordUsuario();
                    break;
                case 3:
                    salirMenuActualizarUsuario = true;
                    break;
                default:
                    System.out.println("<< Valor incorrecto, intente nuevamente >>");
            }
        }
    }

    //Actualizar nombre de usuario
    public static void modificaNombreUsuario() throws MiExcepcion {
        System.out.println("\n*** Modificar por nombre de usuario ***");

        //Instancia
        Funciones funciones = new Funciones();

        //Obtiene email
        String emailUsuarioConsola = funciones.obtenerStringConsola("Ingrese el correo del usuario : " , "Error en el correo, no contiene informacion");

        //Obtiene nombre de usuario
        String nombreUsuarioConsola = funciones.obtenerStringConsola("Ingresa el nombre del usuario: " , "Error en el nombre del usuario, no contiene informacion");

        //Modifica
        libreria.actualizarNombreUsuario(emailUsuarioConsola , nombreUsuarioConsola);
    }

    //Actualiza password
    public static void modificarPasswordUsuario() throws MiExcepcion {
        System.out.println("\n*** Modificar por password ***");

        //Instancia
        Funciones funciones = new Funciones();

        //Obtiene email
        String emailUsuarioConsola = funciones.obtenerStringConsola("Ingrese el correo: " , "Error en el correo, no contiene informacion");

        //Obtiene password
        String passwordUsuarioConsola = funciones.obtenerStringConsola("Ingresa el password: " , "Error en el password, no contiene informacion");

        //Modifica
        libreria.actualizarPasswordUsuario(emailUsuarioConsola , passwordUsuarioConsola);
    }

    //Baja libro
    public static void bajaUsuario() throws MiExcepcion {
        System.out.println("\n*** Baja de usuarios ***");

        //Muestra usuarios
        libreria.mostrarUsuario();

        //Instancia
        Funciones funciones = new Funciones();

        //Obtiene correo
        String emailUsuarioConsola = funciones.obtenerStringConsola("Ingrese el correo: " , "Error en el correo, no contiene informacion");

        //Elimina
        libreria.eliminarUsuario(emailUsuarioConsola);

    }


}
