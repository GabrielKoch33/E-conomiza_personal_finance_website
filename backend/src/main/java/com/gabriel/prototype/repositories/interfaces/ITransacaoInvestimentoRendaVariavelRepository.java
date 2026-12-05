package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoInvestimentoRendaVariavel;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoInvestimentoRendaVariavelRepository {

    Long save(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException;

    int update(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException;

    int deleteById(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException;

    Optional<TransacaoInvestimentoRendaVariavel> findById(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException;
}
