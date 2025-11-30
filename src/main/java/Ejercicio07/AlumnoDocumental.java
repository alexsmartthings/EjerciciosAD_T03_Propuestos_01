/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio07;

import com.google.gson.*;
import java.io.*;
import java.util.*;

/**
 *
 * @author aleja
 */
public class AlumnoDocumental {
    final String jsonFile = "alumnos.json";
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public void guardar(List<Map<String, Object>> alumnos) throws IOException {
        try (Writer w = new FileWriter(jsonFile)) {
            gson.toJson(alumnos, w);
        }
    }

    public List<Map<String, Object>> leer() throws IOException {
        try (Reader r = new FileReader(jsonFile)) {
            return gson.fromJson(r, List.class);
        }
    }
}
