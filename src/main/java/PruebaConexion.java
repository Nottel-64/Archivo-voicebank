import dao.ConexionBD;
import dao.MySqlVocaloidDao;
import model.Vocaloid;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {
    public static void main(String[] args) {
        try (Connection conn = ConexionBD.getConnection()) {
            System.out.println("Conectado a: " + conn.getCatalog());

            // Prueba del DAO: lista los Vocaloid que hay en la tabla
            new MySqlVocaloidDao().listar().forEach(System.out::println);

            // Descomenta SOLO para probar el INSERT (cada ejecución agrega otra fila):
            // MySqlVocaloidDao dao = new MySqlVocaloidDao();
            // Vocaloid miku = new Vocaloid("Hatsune Miku", 3.5, 2.0, true, false);
            // dao.insertar(miku);
            // System.out.println("Insertado con id " + miku.getId());

        } catch (SQLException e) {
            System.err.println("No se pudo conectar: " + e.getMessage());
        }
    }
}
