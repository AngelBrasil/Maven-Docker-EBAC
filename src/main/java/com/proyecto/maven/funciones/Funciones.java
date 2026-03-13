package com.proyecto.maven.funciones;

import java.util.Scanner;

public class Funciones {
    public String obtenerStringConsola(String mensaje , String error){
        //Instancia
        Scanner obtenerDatosDeConsola = new Scanner(System.in);
        //Obtiene valor titulo
        String stringConsola = "";
        Boolean esValido = false;
        while (!(esValido)){
            //Obtener datos de consola titulo del libro
            System.out.print(mensaje);
            stringConsola = obtenerDatosDeConsola.nextLine();

            //Valida que tenga información
            if (stringConsola.isEmpty()){
                System.out.println(error);
            }else {
                esValido = true;
            }
        }
        return stringConsola;
    }
}
