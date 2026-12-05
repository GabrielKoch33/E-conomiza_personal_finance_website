package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoMovimentacao;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoMovimentacaoRepository {

    Long save(Connection conn, TransacaoMovimentacao transacaoMovimentacao) throws DataAccessException;

    int update(Connection conn, TransacaoMovimentacao transacaoMovimentacao) throws DataAccessException;

    int deleteById(Connection conn, TransacaoMovimentacao transacaoMovimentacao) throws DataAccessException;

    Optional<TransacaoMovimentacao> findById(Connection conn, TransacaoMovimentacao transacaoMovimentacao) throws DataAccessException;
}
