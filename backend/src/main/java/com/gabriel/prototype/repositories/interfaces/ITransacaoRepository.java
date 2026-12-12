package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoBase;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoRepository {

    TransacaoBase save(Connection conn, TransacaoBase transacao) throws DataAccessException;

    int update(Connection conn, TransacaoBase transacao) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<TransacaoBase> findById(Connection conn, Long id) throws DataAccessException;
}
