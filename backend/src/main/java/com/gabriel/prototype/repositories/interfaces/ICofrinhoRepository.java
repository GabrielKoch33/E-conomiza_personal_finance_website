package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Cofrinho;

import java.sql.Connection;
import java.util.Optional;

public interface ICofrinhoRepository {

    Cofrinho save(Connection conn, Cofrinho cofrinho) throws DataAccessException;

    int update(Connection conn, Cofrinho cofrinho) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<Cofrinho> findById(Connection conn, Long id) throws DataAccessException;
}
