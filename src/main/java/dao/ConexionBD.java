package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://127.0.0.1:3013/voicebank?allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USER = "voicebank_user";
    private static final String PASSWORD = "VeemoLives13";

    private ConexionBD() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void cerrar(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                System.err.println("No se pudo cerrar la conexiÃ³n: " + e.getMessage());
            }
        }
    }
}
