package dao;

import model.Vocaloid;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MySqlVocaloidDao implements VoiceBankDao<Vocaloid> {

    private static final String INSERT =
            "INSERT INTO voicebank (tipo, nombre, max_octavas, min_octavas, tiene_demo, se_puede_prereservar) "
                    + "VALUES ('VOCALOID', ?, ?, ?, ?, ?)";

    private static final String SELECT_ID =
            "SELECT * FROM voicebank WHERE id = ? AND tipo = 'VOCALOID'";

    private static final String SELECT_ALL =
            "SELECT * FROM voicebank WHERE tipo = 'VOCALOID' ORDER BY id";

    private static final String UPDATE =
            "UPDATE voicebank SET nombre = ?, max_octavas = ?, min_octavas = ?, tiene_demo = ?, se_puede_prereservar = ? WHERE id = ? AND tipo = 'VOCALOID'";

    private static final String DELETE =
            "DELETE FROM voicebank WHERE id = ? AND tipo = 'VOCALOID'";

    @Override
    public void insertar(Vocaloid v) throws SQLException {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, v.getNombre());
            ps.setDouble(2, v.getMaxOctavas());
            ps.setDouble(3, v.getMinOctavas());
            ps.setBoolean(4, v.isTieneDemo());
            ps.setBoolean(5, v.isSePuedePreReservar());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    v.setId(keys.getInt(1));
                }
            }
        }
    }

    @Override
    public Optional<Vocaloid> buscarPorId(int id) throws SQLException {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapear(rs)) : Optional.empty();
            }
        }
    }

    @Override
    public List<Vocaloid> listar() throws SQLException {
        List<Vocaloid> lista = new ArrayList<>();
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
    public boolean actualizar(Vocaloid v) throws SQLException {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {
            ps.setString(1, v.getNombre());
            ps.setDouble(2, v.getMaxOctavas());
            ps.setDouble(3, v.getMinOctavas());
            ps.setBoolean(4, v.isTieneDemo());
            ps.setBoolean(5, v.isSePuedePreReservar());
            ps.setInt(6, v.getId());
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

    // Convierte una fila de la tabla en un objeto Vocaloid
    private Vocaloid mapear(ResultSet rs) throws SQLException {
        Vocaloid v = new Vocaloid(
                rs.getString("nombre"),
                rs.getDouble("max_octavas"),
                rs.getDouble("min_octavas"),
                rs.getBoolean("tiene_demo"),
                rs.getBoolean("se_puede_prereservar"));
        v.setId(rs.getInt("id"));
        return v;
    }
}