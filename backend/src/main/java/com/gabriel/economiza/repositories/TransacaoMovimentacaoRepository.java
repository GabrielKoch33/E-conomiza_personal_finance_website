package com.gabriel.economiza.repositories;

import com.gabriel.economiza.exceptions.DataAccessException;
import com.gabriel.economiza.models.TransacaoMovimentacao;
import com.gabriel.economiza.repositories.interfaces.ITransacaoMovimentacaoRepository;
import com.gabriel.economiza.repositories.interfaces.RowMapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Optional;

public class TransacaoMovimentacaoRepository extends RepositorySupport<TransacaoMovimentacao> implements ITransacaoMovimentacaoRepository, RowMapper<TransacaoMovimentacao> {

    private enum Colunas {
        ID("id_transacao_movimentacao"),
        ID_TRANSACAO("id_transacao"),
        TIPO_TRANSACAO("tipo_transacao"),
        ID_CATEGORIA("id_categoria"),
        TIPO_MEIO_PAGAMENTO("tipo_meio_pagamento"),
        DESCRICAO("descricao");

        private final String coluna;

        Colunas(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public TransacaoMovimentacaoRepository() {
        super("tb_transacao_movimentacao", Colunas.ID.getColuna());
    }

    @Override
    protected Long extractId(TransacaoMovimentacao transacaoMovimentacao) {
        return transacaoMovimentacao.getIdTransacaoMovimentacao();
    }

    @Override
    protected LinkedHashMap<String, Object> objectMapper(TransacaoMovimentacao transacaoMovimentacao) {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.ID_TRANSACAO.getColuna(),        transacaoMovimentacao.getId());
        colunas.put(Colunas.TIPO_TRANSACAO.getColuna(),      transacaoMovimentacao.getEnumTipoTransacao());
        colunas.put(Colunas.ID_CATEGORIA.getColuna(),        transacaoMovimentacao.getCategoriaMovimentacao().getId());
        colunas.put(Colunas.TIPO_MEIO_PAGAMENTO.getColuna(), transacaoMovimentacao.getEnumMeioDePagamento());
        colunas.put(Colunas.DESCRICAO.getColuna(),           transacaoMovimentacao.getDescricao());
        return colunas;
    }

    // TODO: definir como carregar os dados de tb_transacao, Usuario e Categoria (ex.: JOIN) para montar TransacaoMovimentacao
    @Override
    public TransacaoMovimentacao rowMapper(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("rowMapper de TransacaoMovimentacao pendente da estratégia de carregamento das tabelas relacionadas.");
    }

    @Override
    public Optional<TransacaoMovimentacao> findById(Connection conn, Long id) throws DataAccessException {
        String sql = "SELECT " + Colunas.ID.getColuna() + ", "
                               + Colunas.ID_TRANSACAO.getColuna() + ", "
                               + Colunas.TIPO_TRANSACAO.getColuna() + ", "
                               + Colunas.ID_CATEGORIA.getColuna() + ", "
                               + Colunas.TIPO_MEIO_PAGAMENTO.getColuna() + ", "
                               + Colunas.DESCRICAO.getColuna() +
                      " FROM " + this.tabela +
                     " WHERE " + this.primaryKey + " = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(rowMapper(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }
}
