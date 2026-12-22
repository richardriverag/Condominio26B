/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.epn.condominio26b.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author ASUS
 */
public class ConexionBD {
 private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=Condominio26B;"
            + "integratedSecurity=true;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
