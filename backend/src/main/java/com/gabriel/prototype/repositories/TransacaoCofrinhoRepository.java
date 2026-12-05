package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoCofrinho;
import com.gabriel.prototype.repositories.interfaces.ITransacaoCofrinhoRepository;

import java.sql.Connection;
import java.util.Optional;

public class TransacaoCofrinhoRepository extends RepositorySupport implements ITransacaoCofrinhoRepository {

    public enum ColunasTransacaoCofrinho {
        ID("id_transacao_cofrinho"),
        ID_TRANSACAO("id_transacao"),
        TIPO_TRANSACAO("tipo_transacao"),
        ID_COFRINHO("id_cofrinho");

        private final String coluna;

        ColunasTransacaoCofrinho(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public TransacaoCofrinhoRepository() {
        super("tb_transacao_cofrinho");
    }

    @Override
    public Long save(Connection conn, TransacaoCofrinho transacaoCofrinho) throws DataAccessException {
        return 0L;
    }

    @Override
    public int update(Connection conn, TransacaoCofrinho transacaoCofrinho) throws DataAccessException {
        return 0;
    }

    @Override
    public int deleteById(Connection conn, TransacaoCofrinho transacaoCofrinho) throws DataAccessException {
        return 0;
    }

    @Override
    public Optional<TransacaoCofrinho> findById(Connection conn, TransacaoCofrinho transacaoCofrinho) throws DataAccessException {
        return Optional.empty();
    }
}
