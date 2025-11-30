/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio03;

import Ejercicio03.AlumnoFileRepository;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author aleja
 */
public class mainAlumnoFileRepo {
    public static void main(String[] args) throws IOException {
        AlumnoFileRepository f = new AlumnoFileRepository();
        f.guardar(List.of("David", "Santiago", "Jose"));
        System.out.println("Alumnos guardados en el fichero.");
        System.out.println("Alumnos: " + f.cargar());
    }    
}
