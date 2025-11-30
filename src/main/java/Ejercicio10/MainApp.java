/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio10;

/**
 *
 * @author aleja
 */
public class MainApp {
    public static void main(String[] args) throws Exception {
        AlumnoService service = new AlumnoService();
        service.agregarAlumno("Alex", 19);
        service.mostrarAlumnos();
    }
}
