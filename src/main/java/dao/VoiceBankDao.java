package dao;

import model.VoiceBank;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface VoiceBankDao<T extends VoiceBank> {

    void insertar(T banco) throws SQLException;

    Optional<T> buscarPorId(int id) throws SQLException;

    List<T> listar() throws SQLException;

    boolean actualizar(T banco) throws SQLException;

    boolean eliminar(int id) throws SQLException;
}
