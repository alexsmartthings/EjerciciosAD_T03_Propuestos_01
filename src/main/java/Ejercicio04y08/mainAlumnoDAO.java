/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio04y08;

import Ejercicio04y08.AlumnoDAO;
import java.sql.SQLException;

/**
 *
 * @author aleja
 */
public class mainAlumnoDAO {
    public static void main(String[] args) throws SQLException {
        AlumnoDAO dao = new AlumnoDAO();
        dao.insertar("Alejandro", 19);
        System.out.println(dao.listar());
    }
}
