package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoBase;
import com.gabriel.prototype.repositories.interfaces.ITransacaoRepository;

import java.sql.Connection;
import java.util.Optional;

public class TransacaoRepository extends RepositorySupport implements ITransacaoRepository {

    public enum ColunasTransacao {
        ID("id_transacao"),
        ID_USUARIO("id_usuario"),
        TIPO_TRANSACAO("tipo_transacao"),
        TIPO_OPERACAO("tipo_operacao"),
        DATA_TRANSACAO("data_transacao"),
        VALOR_TRANSACAO("valor_transacao");

        private final String coluna;

        ColunasTransacao(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public TransacaoRepository() {
        super("tb_transacao");
    }

    @Override
    public Long save(Connection conn, TransacaoBase transacao) throws DataAccessException {
        return 0L;
    }

    @Override
    public int update(Connection conn, TransacaoBase transacao) throws DataAccessException {
        return 0;
    }

    @Override
    public int deleteById(Connection conn, TransacaoBase transacao) throws DataAccessException {
        return 0;
    }

    @Override
    public Optional<TransacaoBase> findById(Connection conn, TransacaoBase transacao) throws DataAccessException {
        return Optional.empty();
    }
}
