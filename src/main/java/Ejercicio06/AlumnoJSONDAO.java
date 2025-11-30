/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio06;

import java.sql.*;

/**
 *
 * @author aleja
 */
public class AlumnoJSONDAO {

    private final String url = "jdbc:mysql://localhost:3306/escuela";
    private final String user = "root";
    private final String pass = "";

    public void mostrarJSON2() throws SQLException {

        try (Connection con = DriverManager.getConnection(url, user, pass); 
            Statement st = con.createStatement(); ResultSet rs = st.executeQuery("SELECT nombre, JSON_EXTRACT(datos, '$.curso') FROM alumno")) {
            while (rs.next()) {
                System.out.println(rs.getString(1) + " - " + rs.getString(2));
            }
        }
    }
}
