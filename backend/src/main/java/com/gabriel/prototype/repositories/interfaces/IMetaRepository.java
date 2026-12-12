package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Meta;

import java.sql.Connection;
import java.util.Optional;

public interface IMetaRepository {

    Meta save(Connection conn, Meta meta) throws DataAccessException;

    int update(Connection conn, Meta meta) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<Meta> findById(Connection conn, Long id) throws DataAccessException;
}
