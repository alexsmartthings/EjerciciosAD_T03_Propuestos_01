/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio05;

/**
 *
 * @author aleja
 */
public class mainEjer05 {
    public static void main(String[] args) {
        AlumnoRepository repo = new AlumnoRepository();
        repo.insertar(new Alumno("Alejandro", 19));
        repo.listar().forEach(a -> System.out.println(a.getNombre()));
    }
}
