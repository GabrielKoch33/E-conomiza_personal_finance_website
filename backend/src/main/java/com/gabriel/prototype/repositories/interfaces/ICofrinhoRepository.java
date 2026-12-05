package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Cofrinho;

import java.sql.Connection;
import java.util.Optional;

public interface ICofrinhoRepository {

    Long save(Connection conn, Cofrinho cofrinho) throws DataAccessException;

    int update(Connection conn, Cofrinho cofrinho) throws DataAccessException;

    int deleteById(Connection conn, Cofrinho cofrinho) throws DataAccessException;

    Optional<Cofrinho> findById(Connection conn, Cofrinho cofrinho) throws DataAccessException;
}
