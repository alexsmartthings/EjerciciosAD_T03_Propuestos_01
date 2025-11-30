/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio10;

import Ejercicio04y08.AlumnoDAO;

/**
 *
 * @author aleja
 */
public class AlumnoService {

    private final AlumnoDAO dao = new AlumnoDAO();

    public void agregarAlumno(String nombre, int edad) throws Exception {
        dao.insertar(nombre, edad);
    }

    public void mostrarAlumnos() throws Exception {
        dao.listar().forEach(System.out::println);
    }
}
