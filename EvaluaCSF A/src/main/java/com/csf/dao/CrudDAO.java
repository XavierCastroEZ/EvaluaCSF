package com.csf.dao;

import com.csf.util.NegocioException;
import java.util.List;
import java.util.Optional;

/** Contrato de persistencia. */
public interface CrudDAO<T> {
    void insertar(T t) throws NegocioException;
    void actualizar(T t) throws NegocioException;
    void eliminar(int id) throws NegocioException;
    Optional<T> buscar(int id) throws NegocioException;
    List<T> listar() throws NegocioException;
}
