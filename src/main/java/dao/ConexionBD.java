package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://127.0.0.1:3307/voicebank?allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USER = "voicebank_user";
    private static final String PASSWORD = "VeemoLives13";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
