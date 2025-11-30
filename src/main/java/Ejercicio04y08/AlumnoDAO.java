/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio04y08;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aleja
 */
public class AlumnoDAO {

    private final String url = "jdbc:mysql://localhost:3306/escuela";
    private final String usuario = "root";
    private final String contra = "";

    public void insertar(String nombre, int edad) throws SQLException {
        String sql = "INSERT INTO alumno(nombre, edad) VALUES (?, ?)";
        try (Connection con = DriverManager.getConnection(url, usuario, contra); 
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setInt(2, edad);
            ps.executeUpdate();
        }
    }

    public List<String> listar() throws SQLException {
        List<String> alumnos = new ArrayList<>();
        try (Connection con = DriverManager.getConnection(url, usuario, contra); 
                Statement st = con.createStatement(); ResultSet rs = st.executeQuery("SELECT nombre FROM alumno")) {
            while (rs.next()) {
                alumnos.add(rs.getString("nombre"));
            }
        }
        return alumnos;
    }

    public static void main(String[] args) throws SQLException {

    }
}
