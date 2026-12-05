package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoInvestimentoCripto;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoInvestimentoCriptoRepository {

    Long save(Connection conn, TransacaoInvestimentoCripto investimentoCripto) throws DataAccessException;

    int update(Connection conn, TransacaoInvestimentoCripto investimentoCripto) throws DataAccessException;

    int deleteById(Connection conn, TransacaoInvestimentoCripto investimentoCripto) throws DataAccessException;

    Optional<TransacaoInvestimentoCripto> findById(Connection conn, TransacaoInvestimentoCripto investimentoCripto) throws DataAccessException;
}
