package com.proyecto.maven.excepciones;

public class MiExcepcion extends Exception{
    public MiExcepcion(String mensaje){
        super("Ocurrio un error " + mensaje);
    }
}
