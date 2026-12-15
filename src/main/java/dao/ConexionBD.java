package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3013/voicebank";
    private static final String USUARIO = "root"; // la app NO usa root
    private static final String CLAVE = "voicebank123";

    private ConexionBD() {
        // clase de utilidad: no se instancia
    }

    /** Abre una conexión nueva. Quien la pide debe cerrarla (try-with-resources). */
    public static Connection obtener() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
