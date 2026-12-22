package ec.edu.epn.condominio26b.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL =
            "jdbc:sqlserver://condominio26b-epn-fr.database.windows.net:1433;"
            + "databaseName=condominioB;encrypt=true;trustServerCertificate=false;"
            + "loginTimeout=60;";

    public static Connection conectar() throws SQLException {
        return conectar(System.getenv("AZURE_SQL_USER"), System.getenv("AZURE_SQL_PASSWORD"));
    }

    public static Connection conectar(String usuario, String clave) throws SQLException {
        if (usuario == null || usuario.isBlank() || clave == null || clave.isEmpty()) {
            throw new SQLException("Faltan las credenciales de Azure SQL.");
        }
        return DriverManager.getConnection(URL, usuario.strip(), clave);
    }
}
