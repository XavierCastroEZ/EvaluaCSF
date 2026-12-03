package com.csf.dao;

import com.csf.util.Db;
import com.csf.util.NegocioException;
import java.util.List;
import java.util.Optional;

/** Clase abstracta con el comportamiento común de los DAO: listar, buscar y eliminar por id. */
public abstract class BaseDAO<T> implements CrudDAO<T> {
    protected abstract String tabla();
    protected abstract Db.Mapper<T> mapper();

    @Override public List<T> listar() throws NegocioException {
        return Db.query("SELECT * FROM " + tabla() + " ORDER BY id", mapper());
    }

    @Override public Optional<T> buscar(int id) throws NegocioException {
        return Db.query("SELECT * FROM " + tabla() + " WHERE id=?", mapper(), id).stream().findFirst();
    }

    @Override public void eliminar(int id) throws NegocioException {
        if (Db.exec("DELETE FROM " + tabla() + " WHERE id=?", id) == 0) throw new NegocioException("El registro no existe");
    }
}
