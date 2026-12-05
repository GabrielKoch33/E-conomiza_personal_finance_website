package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Categoria;

import java.sql.Connection;
import java.util.Optional;

public interface ICategoriaRepository {

    Long save(Connection conn, Categoria categoria) throws DataAccessException;

    int update(Connection conn, Categoria categoria) throws DataAccessException;

    int deleteById(Connection conn, Categoria categoria) throws DataAccessException;

    Optional<Categoria> findById(Connection conn, Categoria categoria) throws DataAccessException;
}
