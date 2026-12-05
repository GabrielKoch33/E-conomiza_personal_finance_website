package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoInvestimento;
import com.gabriel.prototype.repositories.interfaces.ITransacaoInvestimentoRepository;

import java.sql.Connection;
import java.util.Optional;

public class TransacaoInvestimentoRepository extends RepositorySupport implements ITransacaoInvestimentoRepository {

    public enum ColunasTransacaoInvestimento {
        ID("id_transacao_investimento"),
        ID_TRANSACAO("id_transacao"),
        TIPO_TRANSACAO("tipo_transacao"),
        TIPO_INVESTIMENTO("tipo_investimento");

        private final String coluna;

        ColunasTransacaoInvestimento(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public TransacaoInvestimentoRepository() {
        super("tb_transacao_investimento");
    }

    @Override
    public Long save(Connection conn, TransacaoInvestimento transacaoInvestimento) throws DataAccessException {
        return 0L;
    }

    @Override
    public int update(Connection conn, TransacaoInvestimento transacaoInvestimento) throws DataAccessException {
        return 0;
    }

    @Override
    public int deleteById(Connection conn, TransacaoInvestimento transacaoInvestimento) throws DataAccessException {
        return 0;
    }

    @Override
    public Optional<TransacaoInvestimento> findById(Connection conn, TransacaoInvestimento transacaoInvestimento) throws DataAccessException {
        return Optional.empty();
    }
}
