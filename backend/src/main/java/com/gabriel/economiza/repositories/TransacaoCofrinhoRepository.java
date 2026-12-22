package com.gabriel.economiza.repositories;

import com.gabriel.economiza.exceptions.DataAccessException;
import com.gabriel.economiza.models.TransacaoCofrinho;
import com.gabriel.economiza.repositories.interfaces.ITransacaoCofrinhoRepository;
import com.gabriel.economiza.repositories.interfaces.RowMapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Optional;

public class TransacaoCofrinhoRepository extends RepositorySupport<TransacaoCofrinho> implements ITransacaoCofrinhoRepository, RowMapper<TransacaoCofrinho> {

    private enum Colunas {
        ID("id_transacao_cofrinho"),
        ID_TRANSACAO("id_transacao"),
        TIPO_TRANSACAO("tipo_transacao"),
        ID_COFRINHO("id_cofrinho");

        private final String coluna;

        Colunas(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public TransacaoCofrinhoRepository() {
        super("tb_transacao_cofrinho", Colunas.ID.getColuna());
    }

    @Override
    protected Long extractId(TransacaoCofrinho transacaoCofrinho) {
        return transacaoCofrinho.getIdTransacaoCofrinho();
    }

    @Override
    protected LinkedHashMap<String, Object> objectMapper(TransacaoCofrinho transacaoCofrinho) {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.ID_TRANSACAO.getColuna(),   transacaoCofrinho.getId());
        colunas.put(Colunas.TIPO_TRANSACAO.getColuna(), transacaoCofrinho.getEnumTipoTransacao());
        colunas.put(Colunas.ID_COFRINHO.getColuna(),    transacaoCofrinho.getCofrinho().getId());
        return colunas;
    }

    // TODO: definir como carregar os dados de tb_transacao, Usuario e Cofrinho (ex.: JOIN) para montar TransacaoCofrinho
    @Override
    public TransacaoCofrinho rowMapper(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("rowMapper de TransacaoCofrinho pendente da estratégia de carregamento das tabelas relacionadas.");
    }

    @Override
    public Optional<TransacaoCofrinho> findById(Connection conn, Long id) throws DataAccessException {
        String sql = "SELECT " + Colunas.ID.getColuna() + ", "
                               + Colunas.ID_TRANSACAO.getColuna() + ", "
                               + Colunas.TIPO_TRANSACAO.getColuna() + ", "
                               + Colunas.ID_COFRINHO.getColuna() +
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
