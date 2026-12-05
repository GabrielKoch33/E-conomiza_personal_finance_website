package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoInvestimentoRendaVariavel;
import com.gabriel.prototype.repositories.interfaces.ITransacaoInvestimentoRendaVariavelRepository;

import java.sql.Connection;
import java.util.Optional;

public class TransacaoInvestimentoRendaVariavelRepository extends RepositorySupport implements ITransacaoInvestimentoRendaVariavelRepository {

    public enum ColunasInvestimentoRendaVariavel {
        ID("id_investimento_renda_variavel"),
        ID_TRANSACAO_INVESTIMENTO("id_transacao_investimento"),
        TIPO_INVESTIMENTO("tipo_investimento"),
        TIPO_RENDA_VARIAVEL("tipo_renda_variavel"),
        TICKER("ticker"),
        QUANTIDADE("quantidade");

        private final String coluna;

        ColunasInvestimentoRendaVariavel(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public TransacaoInvestimentoRendaVariavelRepository() {
        super("tb_investimento_renda_variavel");
    }

    @Override
    public Long save(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException {
        return 0L;
    }

    @Override
    public int update(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException {
        return 0;
    }

    @Override
    public int deleteById(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException {
        return 0;
    }

    @Override
    public Optional<TransacaoInvestimentoRendaVariavel> findById(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException {
        return Optional.empty();
    }
}
