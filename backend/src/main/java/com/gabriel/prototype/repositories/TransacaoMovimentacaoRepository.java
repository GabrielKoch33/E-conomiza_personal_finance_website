package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.TransacaoMovimentacao;
import com.gabriel.prototype.repositories.interfaces.ITransacaoMovimentacaoRepository;

import java.sql.Connection;
import java.util.Optional;

public class TransacaoMovimentacaoRepository extends RepositorySupport implements ITransacaoMovimentacaoRepository {

    public enum ColunasTransacaoMovimentacao {
        ID("id_transacao_movimentacao"),
        ID_TRANSACAO("id_transacao"),
        TIPO_TRANSACAO("tipo_transacao"),
        ID_CATEGORIA("id_categoria"),
        TIPO_MEIO_PAGAMENTO("tipo_meio_pagamento"),
        DESCRICAO("descricao");

        private final String coluna;

        ColunasTransacaoMovimentacao(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public TransacaoMovimentacaoRepository() {
        super("tb_transacao_movimentacao");
    }

    @Override
    public Long save(Connection conn, TransacaoMovimentacao transacaoMovimentacao) throws DataAccessException {
        return 0L;
    }

    @Override
    public int update(Connection conn, TransacaoMovimentacao transacaoMovimentacao) throws DataAccessException {
        return 0;
    }

    @Override
    public int deleteById(Connection conn, TransacaoMovimentacao transacaoMovimentacao) throws DataAccessException {
        return 0;
    }

    @Override
    public Optional<TransacaoMovimentacao> findById(Connection conn, TransacaoMovimentacao transacaoMovimentacao) throws DataAccessException {
        return Optional.empty();
    }
}
