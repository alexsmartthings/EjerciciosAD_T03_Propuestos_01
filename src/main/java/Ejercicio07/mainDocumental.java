/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio07;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author aleja
 */
public class mainDocumental {

public static void main(String[] args) throws IOException {
        AlumnoDocumental doc = new AlumnoDocumental();
        List<Map<String, Object>> lista = new ArrayList<>();
        
        lista.add(Map.of("nombre", "Alejandro", "edad", 19, "curso", "2DAM"));
        lista.add(Map.of("nombre", "Pablo", "edad", 17, "curso", "2DAM"));

        doc.guardar(lista);
        System.out.println("Alumnos guardados en " + doc.jsonFile);

        List<Map<String, Object>> leidos = doc.leer();
        System.out.println("Leidos del JSON: " + leidos);
    }

}
