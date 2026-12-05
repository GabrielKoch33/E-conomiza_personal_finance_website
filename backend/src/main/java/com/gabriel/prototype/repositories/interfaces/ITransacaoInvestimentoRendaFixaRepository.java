package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoInvestimentoRendaFixa;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoInvestimentoRendaFixaRepository {

    Long save(Connection conn, TransacaoInvestimentoRendaFixa investimentoRendaFixa) throws DataAccessException;

    int update(Connection conn, TransacaoInvestimentoRendaFixa investimentoRendaFixa) throws DataAccessException;

    int deleteById(Connection conn, TransacaoInvestimentoRendaFixa investimentoRendaFixa) throws DataAccessException;

    Optional<TransacaoInvestimentoRendaFixa> findById(Connection conn, TransacaoInvestimentoRendaFixa investimentoRendaFixa) throws DataAccessException;
}
