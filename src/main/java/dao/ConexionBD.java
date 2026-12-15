package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3307/voicebank?allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USER = "voicebank_user";
    private static final String PASSWORD = "VeemoLives13";

    public static Connection obtener() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
