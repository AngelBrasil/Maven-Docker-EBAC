package com.proyecto.maven.libreria;

import com.proyecto.maven.autor.Autor;
import com.proyecto.maven.excepciones.MiExcepcion;
import com.proyecto.maven.libro.Libro;
import com.proyecto.maven.usuario.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.print.Book;

import static org.junit.jupiter.api.Assertions.*;

public class LibreriaTest {

    //Atributos
    private Libreria libreria;
    private Autor autor;
    private Usuario usuario;
    private Libro libro;

    @BeforeEach
    void setUp() throws Exception {
        //Instancia
        libreria = new Libreria();

        //Crea autor
        autor = new Autor("Gabriel", "García Márquez", "Novelista colombiano");

        //Crea libro
        libro = new Libro("Cien años de soledad", autor, 1967, "ISBN-001");

        //Crea usuario
        usuario = new Usuario("AngelUser" , "angel@mail.com","admin1234");

        //Agrega autor a libreria
        libreria.agregarAutor(autor);

        //Agrega libro a libreria
        libreria.agregarLibro(libro);

        //Agrega usuario
        libreria.agregarUsuario(usuario);
    }

    @Test
    public void localizaLibroPorIsnb() {
        //Localiza libro por isbn
        Libro isnbLibro = libreria.localizaLibroPorIsnb("ISBN-001");

        //Valida
        assertEquals(libro, isnbLibro);
    }

        @Test
        public void agregarLibro() {
            //Localiza libro por isbn
            Libro localizaLibro = libreria.localizaLibroPorIsnb("ISBN-001");

            //Valida
            assertNotNull(localizaLibro);
            assertEquals("Cien años de soledad", localizaLibro.getTitulo());
            assertEquals(1967, localizaLibro.getAnioPublicacion());
        }

        @Test
        public void eliminarLibro() throws MiExcepcion {
            //Elimina
            libreria.eliminarLibro("ISBN-001");

            //Localiza
            Libro eliminarLibro = libreria.localizaLibroPorIsnb("ISBN-001");

            //Valida
            assertNull(eliminarLibro);
        }

        @Test
        public void actualizarTituloLibro() {
            //Localiza libro por isbn
            Libro libroModificar = libreria.localizaLibroPorIsnb("ISBN-001");

            //Modifica
            libroModificar.setTitulo("Cien años de soledad (Edición especial)");

            //Valida
            assertNotNull(libroModificar);
            assertEquals(
                    "Cien años de soledad (Edición especial)",
                    libroModificar.getTitulo()
            );
        }

        @Test
        public void actualizarAnioPublicacionLibro() {
            //Localiza libro por isbn
            Libro libroModificar = libreria.localizaLibroPorIsnb("ISBN-001");

            //Modifica
            libroModificar.setAnioPublicacion(1969);

            //Valida
            assertNotNull(libroModificar);
            assertEquals(
                    1969,
                    libroModificar.getAnioPublicacion()
            );
        }

        @Test
        public void mostrarLibro() {
            //Obtiene libro
            String libroResultado = libro.toString();

            //Valida
            assertNotNull(libroResultado);
            assertTrue(libroResultado.contains("Cien años de soledad"));
            assertTrue(libroResultado.contains("Gabriel"));
            assertTrue(libroResultado.contains("1967"));
            assertTrue(libroResultado.contains("ISBN-001"));
        }

        @Test
        public void agregarAutor() {
            //Localiza autor
            Autor localizaAutor = libreria.localizarAutor("Gabriel" , "García Márquez");

            //Valida
            assertNotNull(localizaAutor);
            assertEquals("Gabriel", localizaAutor.getNombre());
            assertEquals("García Márquez", localizaAutor.getApellido());
            assertEquals("Novelista colombiano", localizaAutor.getBiografia());
            assertTrue(localizaAutor.getLibrosPublicados().isEmpty());
        }

        @Test
        public void localizarAutor() {
            //Localiza autor por nombre y apellido
            Autor localizarAutor = libreria.localizarAutor("Gabriel" , "García Márquez");

            //Valida
            assertEquals(autor, localizarAutor);
        }

        @Test
        public void eliminarAutor() {
            //Elimina
            libreria.eliminarAutor("Gabriel" , "García Márquez");

            //Localiza
            Autor eliminarAutor = libreria.localizarAutor("Gabriel" , "García Márquez");

            //Valida
            assertNull(eliminarAutor);
        }

        @Test
        public void actualizarActor() {
            //Localiza autor
            Autor autorModificar = libreria.localizarAutor("Gabriel" , "García Márquez");
            //Modifica
            autorModificar.setBiografia("Novelista colombiano (Actualizacion)");

            //Valida
            assertNotNull(autorModificar);
            assertEquals(
                    "Novelista colombiano (Actualizacion)",
                    autor.getBiografia()
            );

        }

        @Test
        public void mostrarAutor() {
            //Obtiene autor
            String autorResultado = autor.toString();

            //Valida
            assertNotNull(autorResultado);
            assertTrue(autorResultado.contains("Gabriel"));
            assertTrue(autorResultado.contains("García Márquez"));
            assertTrue(autorResultado.contains("Novelista colombiano"));
        }

        @Test
        public void localizarUsuario() {
            //Valida
            assertEquals("AngelUser", usuario.getNombre());
            assertEquals("angel@mail.com", usuario.getEmail());
            assertEquals("admin1234", usuario.getPassword());
        }

        @Test
        public void agregarUsuario() {
            //Localiza usuario
            Usuario localizaUsuario = libreria.localizarUsuario("angel@mail.com");

            //Valida
            assertNotNull(localizaUsuario);
            assertEquals("AngelUser", localizaUsuario.getNombre());
            assertEquals("angel@mail.com", localizaUsuario.getEmail());
            assertEquals("admin1234", localizaUsuario.getPassword());
            assertTrue(localizaUsuario.getLibrosPrestados().isEmpty());
        }

        @Test
        public void eliminarUsuario() {
            //Elimina
            libreria.eliminarUsuario("angel@mail.com");

            //Localiza
            Usuario eliminarUsuario = libreria.localizarUsuario("angel@mail.com");

            //Valida
            assertNull(eliminarUsuario);
        }

        @Test
        public void actualizarNombreUsuario() {
            //Localiza usuario
            Usuario usuarioModificar = libreria.localizarUsuario("angel@mail.com");
            //Modifica
            usuarioModificar.setNombre("AngelUser (Actualizacion)");

            //Valida
            assertNotNull(usuarioModificar);
            assertEquals(
                    "AngelUser (Actualizacion)",
                    usuario.getNombre()
            );
        }

        @Test
        public void actualizarPasswordUsuario() {
            //Localiza usuario
            Usuario usuarioModificar = libreria.localizarUsuario("angel@mail.com");
            //Modifica
            usuarioModificar.setPassword("admin1234 (Actualizacion)");

            //Valida
            assertNotNull(usuarioModificar);
            assertEquals(
                    "admin1234 (Actualizacion)",
                    usuario.getPassword()
            );
        }

        @Test
        public void mostrarUsuario() {
            //Obtiene usuario
            String usuarioResultado = usuario.toString();

            //Valida
            assertNotNull(usuarioResultado);
            assertTrue(usuarioResultado.contains("AngelUser"));
            assertTrue(usuarioResultado.contains("angel@mail.com"));
        }
}