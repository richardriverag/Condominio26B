package ec.edu.epn.condominio26b;

import ec.edu.epn.condominio26b.config.ConexionBD;
import java.sql.*;
import java.util.Arrays;
import javax.swing.*;

public class Condominio26B {
    public static void main(String[] args) throws SQLException {
        String usuario = System.getenv("AZURE_SQL_USER");
        String clave = System.getenv("AZURE_SQL_PASSWORD");
        if (usuario == null || usuario.isBlank() || clave == null || clave.isEmpty()) {
            JTextField nombre = new JTextField(usuario, 24);
            JPasswordField campo = new JPasswordField(24);
            Object[] campos = {"Usuario SQL", nombre, "Clave", campo};
            int opcion = JOptionPane.showConfirmDialog(null, campos,
                    "Azure SQL - condominioB", JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);
            if (opcion != JOptionPane.OK_OPTION) return;
            usuario = nombre.getText();
            char[] caracteres = campo.getPassword();
            campo.setText("");
            clave = new String(caracteres);
            Arrays.fill(caracteres, (char) 0);
        }
        try (Connection conexion = ConexionBD.conectar(usuario, clave)) {
            System.out.println("Base conectada: " + conexion.getCatalog());
            String sql = "SELECT TOP (1) mensaje FROM dbo.PruebaConexion ORDER BY id";
            try (Statement consulta = conexion.createStatement();
                 ResultSet filas = consulta.executeQuery(sql)) {
                System.out.println(filas.next() ? filas.getString(1) : "Tabla sin registros");
            }
        }
    }
}
