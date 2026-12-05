package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoInvestimentoCripto;
import com.gabriel.prototype.repositories.interfaces.ITransacaoInvestimentoCriptoRepository;

import java.sql.Connection;
import java.util.Optional;

public class TransacaoInvestimentoCriptoRepository extends RepositorySupport implements ITransacaoInvestimentoCriptoRepository {

    public enum ColunasInvestimentoCripto {
        ID("id_investimento_cripto"),
        ID_TRANSACAO_INVESTIMENTO("id_transacao_investimento"),
        TIPO_INVESTIMENTO("tipo_investimento"),
        TICKER("ticker"),
        QUANTIDADE("quantidade");

        private final String coluna;

        ColunasInvestimentoCripto(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public TransacaoInvestimentoCriptoRepository() {
        super("tb_investimento_cripto");
    }

    @Override
    public Long save(Connection conn, TransacaoInvestimentoCripto investimentoCripto) throws DataAccessException {
        return 0L;
    }

    @Override
    public int update(Connection conn, TransacaoInvestimentoCripto investimentoCripto) throws DataAccessException {
        return 0;
    }

    @Override
    public int deleteById(Connection conn, TransacaoInvestimentoCripto investimentoCripto) throws DataAccessException {
        return 0;
    }

    @Override
    public Optional<TransacaoInvestimentoCripto> findById(Connection conn, TransacaoInvestimentoCripto investimentoCripto) throws DataAccessException {
        return Optional.empty();
    }
}
