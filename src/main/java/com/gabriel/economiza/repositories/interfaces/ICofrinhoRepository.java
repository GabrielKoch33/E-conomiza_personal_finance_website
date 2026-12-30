package com.gabriel.economiza.repositories.interfaces;

import com.gabriel.economiza.exceptions.DataAccessException;
import com.gabriel.economiza.models.Cofrinho;

import java.sql.Connection;
import java.util.Optional;

public interface ICofrinhoRepository {

    Cofrinho save(Connection conn, Cofrinho cofrinho) throws DataAccessException;

    int update(Connection conn, Cofrinho cofrinho) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<Cofrinho> findById(Connection conn, Long id) throws DataAccessException;
}
