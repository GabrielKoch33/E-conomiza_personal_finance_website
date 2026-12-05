package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoInvestimentoRendaFixa;
import com.gabriel.prototype.repositories.interfaces.ITransacaoInvestimentoRendaFixaRepository;

import java.sql.Connection;
import java.util.Optional;

public class TransacaoInvestimentoRendaFixaRepository extends RepositorySupport implements ITransacaoInvestimentoRendaFixaRepository {

    public enum ColunasInvestimentoRendaFixa {
        ID("id_investimento_renda_fixa"),
        ID_TRANSACAO_INVESTIMENTO("id_transacao_investimento"),
        TIPO_INVESTIMENTO("tipo_investimento"),
        TIPO_RENDA_FIXA("tipo_renda_fixa"),
        NOME_TITULO("nome_titulo"),
        INDEXADOR("indexador"),
        TAXA("taxa"),
        VENCIMENTO("vencimento");

        private final String coluna;

        ColunasInvestimentoRendaFixa(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public TransacaoInvestimentoRendaFixaRepository() {
        super("tb_investimento_renda_fixa");
    }

    @Override
    public Long save(Connection conn, TransacaoInvestimentoRendaFixa investimentoRendaFixa) throws DataAccessException {
        return 0L;
    }

    @Override
    public int update(Connection conn, TransacaoInvestimentoRendaFixa investimentoRendaFixa) throws DataAccessException {
        return 0;
    }

    @Override
    public int deleteById(Connection conn, TransacaoInvestimentoRendaFixa investimentoRendaFixa) throws DataAccessException {
        return 0;
    }

    @Override
    public Optional<TransacaoInvestimentoRendaFixa> findById(Connection conn, TransacaoInvestimentoRendaFixa investimentoRendaFixa) throws DataAccessException {
        return Optional.empty();
    }
}
