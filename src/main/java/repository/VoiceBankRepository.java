package repository;

import dao.VoiceBankDao;
import dao.MySqlUtauloidDao;
import dao.MySqlVocaloidDao;
import model.Utauloid;
import model.Vocaloid;
import model.VoiceBank;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Une los dos DAO para que el resto del programa (el controlador)
 * trabaje con VoiceBank sin preocuparse de qué tipo es.
 */
public class VoiceBankRepository {

    private final VoiceBankDao<Vocaloid> vocaloidDao;
    private final VoiceBankDao<Utauloid> utauloidDao;

    public VoiceBankRepository() {
        this(new MySqlVocaloidDao(), new MySqlUtauloidDao());
    }

    public VoiceBankRepository(VoiceBankDao<Vocaloid> vocaloidDao, VoiceBankDao<Utauloid> utauloidDao) {
        this.vocaloidDao = vocaloidDao;
        this.utauloidDao = utauloidDao;
    }

    public void guardar(VoiceBank banco) throws SQLException {
        if (banco instanceof Vocaloid) {
            vocaloidDao.insertar((Vocaloid) banco);
        } else if (banco instanceof Utauloid) {
            utauloidDao.insertar((Utauloid) banco);
        } else {
            throw new IllegalArgumentException("Tipo de VoiceBank no soportado.");
        }
    }

    public boolean actualizar(VoiceBank banco) throws SQLException {
        if (banco instanceof Vocaloid) {
            return vocaloidDao.actualizar((Vocaloid) banco);
        } else if (banco instanceof Utauloid) {
            return utauloidDao.actualizar((Utauloid) banco);
        }
        throw new IllegalArgumentException("Tipo de VoiceBank no soportado.");
    }

    public boolean eliminar(VoiceBank banco) throws SQLException {
        if (banco instanceof Vocaloid) {
            return vocaloidDao.eliminar(banco.getId());
        } else if (banco instanceof Utauloid) {
            return utauloidDao.eliminar(banco.getId());
        }
        throw new IllegalArgumentException("Tipo de VoiceBank no soportado.");
    }

    public List<VoiceBank> listarTodos() throws SQLException {
        List<VoiceBank> todos = new ArrayList<>();
        todos.addAll(vocaloidDao.listar());
        todos.addAll(utauloidDao.listar());
        todos.sort(Comparator.comparingInt(VoiceBank::getId));
        return todos;
    }
}
