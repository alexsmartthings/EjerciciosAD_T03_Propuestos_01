/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package Ejercicio03;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aleja
 */
public class AlumnoFileRepository {

    private final String fichero = "alumnos.txt";

    public void guardar(List<String> alumnos) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero))) {
            for (String s : alumnos) {
                bw.write(s);
                bw.newLine();
            }
        }
    }

    public List<String> cargar() throws IOException {
        List<String> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lista.add(linea);
            }
        }
        return lista;
    }
}
