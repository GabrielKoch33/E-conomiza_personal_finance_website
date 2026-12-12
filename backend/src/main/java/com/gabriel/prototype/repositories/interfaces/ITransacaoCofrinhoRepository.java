package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoCofrinho;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoCofrinhoRepository {

    TransacaoCofrinho save(Connection conn, TransacaoCofrinho transacaoCofrinho) throws DataAccessException;

    int update(Connection conn, TransacaoCofrinho transacaoCofrinho) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<TransacaoCofrinho> findById(Connection conn, Long id) throws DataAccessException;
}
