/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cifrado;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/cifrar";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConexion() {
        Connection conexion = null;

        try {
            // Cargar driver (opcional en versiones nuevas)
            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión exitosa a la base de datos");

        } catch (ClassNotFoundException e) {
            System.out.println("❌ Error: Driver no encontrado");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("❌ Error en la conexión");
            e.printStackTrace();
        }

        return conexion;
    }
}