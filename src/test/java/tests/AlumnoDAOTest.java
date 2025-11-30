/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tests;

import Ejercicio04y08.AlumnoDAO;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.sql.SQLException;

/**
 *
 * @author aleja
 */
public class AlumnoDAOTest {
    @Test
    void testInsertarAlumno() {
        AlumnoDAO dao = new AlumnoDAO();
        assertDoesNotThrow(() -> dao.insertar("Alejandro", 19));
    }
}
