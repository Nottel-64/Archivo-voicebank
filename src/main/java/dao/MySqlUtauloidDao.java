package dao;

import model.Utauloid;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MySqlUtauloidDao implements VoiceBankDao<Utauloid> {

    private static final String INSERT =
            "INSERT INTO voicebank (tipo, nombre, max_octavas, min_octavas, ultima_update, tiene_copyright) "
                    + "VALUES ('UTAULOID', ?, ?, ?, ?, ?)";

    private static final String SELECT_ID =
            "SELECT * FROM voicebank WHERE id = ? AND tipo = 'UTAULOID'";

    private static final String SELECT_ALL =
            "SELECT * FROM voicebank WHERE tipo = 'UTAULOID' ORDER BY id";

    private static final String UPDATE =
            "UPDATE voicebank SET nombre = ?, max_octavas = ?, min_octavas = ?, ultima_update = ?, tiene_copyright = ? WHERE id = ? AND tipo = 'UTAULOID'";

    private static final String DELETE =
            "DELETE FROM voicebank WHERE id = ? AND tipo = 'UTAULOID'";

    @Override
    public void insertar(Utauloid u) throws SQLException {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getNombre());
            ps.setDouble(2, u.getMaxOctavas());
            ps.setDouble(3, u.getMinOctavas());
            ps.setInt(4, u.getUltimaUpdate());
            ps.setBoolean(5, u.tieneCopyright());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    u.setId(keys.getInt(1));
                }
            }
        }
    }

    @Override
    public Optional<Utauloid> buscarPorId(int id) throws SQLException {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapear(rs)) : Optional.empty();
            }
        }
    }

    @Override
    public List<Utauloid> listar() throws SQLException {
        List<Utauloid> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public boolean actualizar(Utauloid u) throws SQLException {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {
            ps.setString(1, u.getNombre());
            ps.setDouble(2, u.getMaxOctavas());
            ps.setDouble(3, u.getMinOctavas());
            ps.setInt(4, u.getUltimaUpdate());
            ps.setBoolean(5, u.tieneCopyright());
            ps.setInt(6, u.getId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // Convierte una fila de la tabla en un objeto Utauloid
    private Utauloid mapear(ResultSet rs) throws SQLException {
        Utauloid u = new Utauloid(
                rs.getString("nombre"),
                rs.getDouble("max_octavas"),
                rs.getDouble("min_octavas"),
                rs.getInt("ultima_update"));
        u.copyRight(rs.getBoolean("tiene_copyright"));
        u.setId(rs.getInt("id"));
        return u;
    }
}
