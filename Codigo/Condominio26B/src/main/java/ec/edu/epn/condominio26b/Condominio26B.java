/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.epn.condominio26b;
import ec.edu.epn.condominio26b.config.ConexionBD;
import java.sql.Connection;
import java.sql.SQLException;
/**
 *
 * @author ASUS
 */
public class Condominio26B {

    public static void main(String[] args) {

        try (Connection conexion = ConexionBD.conectar()) {

            System.out.println("Conexión exitosa");
            System.out.println("Base de datos: "
                    + conexion.getCatalog());

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
