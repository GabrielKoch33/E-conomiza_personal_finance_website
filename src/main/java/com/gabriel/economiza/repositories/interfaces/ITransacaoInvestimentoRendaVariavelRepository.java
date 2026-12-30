package com.gabriel.economiza.repositories.interfaces;

import com.gabriel.economiza.exceptions.DataAccessException;
import com.gabriel.economiza.models.TransacaoInvestimentoRendaVariavel;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoInvestimentoRendaVariavelRepository {

    TransacaoInvestimentoRendaVariavel save(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException;

    int update(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<TransacaoInvestimentoRendaVariavel> findById(Connection conn, Long id) throws DataAccessException;
}
