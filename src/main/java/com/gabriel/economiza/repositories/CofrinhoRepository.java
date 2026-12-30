package com.gabriel.economiza.repositories;

import com.gabriel.economiza.exceptions.DataAccessException;
import com.gabriel.economiza.models.Cofrinho;
import com.gabriel.economiza.repositories.interfaces.ICofrinhoRepository;
import com.gabriel.economiza.repositories.interfaces.RowMapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Optional;

public class CofrinhoRepository extends RepositorySupport<Cofrinho> implements ICofrinhoRepository, RowMapper<Cofrinho> {

    private enum Colunas {
        ID("id_cofrinho"),
        ID_USUARIO_CRIADOR("id_usuario_criador"),
        DATA_CRIACAO("data_criacao"),
        NOME("nome"),
        VALOR_AUTO_DEPOSITO("valor_auto_deposito"),
        HAS_AUTO_DEPOSITO("has_auto_deposito");

        private final String coluna;

        Colunas(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public CofrinhoRepository() {
        super("tb_cofrinho", Colunas.ID.getColuna());
    }

    @Override
    protected Long extractId(Cofrinho cofrinho) {
        return cofrinho.getId();
    }

    @Override
    protected LinkedHashMap<String, Object> objectMapper(Cofrinho cofrinho) {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.ID_USUARIO_CRIADOR.getColuna(),  cofrinho.getUsuarioCriador().getId());
        colunas.put(Colunas.DATA_CRIACAO.getColuna(),        cofrinho.getDataCriacao());
        colunas.put(Colunas.NOME.getColuna(),                cofrinho.getNome());
        colunas.put(Colunas.VALOR_AUTO_DEPOSITO.getColuna(), cofrinho.getValorAutoDeposito());
        colunas.put(Colunas.HAS_AUTO_DEPOSITO.getColuna(),   cofrinho.isHasAutoDeposito());
        return colunas;
    }

    // TODO: definir como obter o Usuario completo (ex.: JOIN com tb_usuario) para montar Cofrinho
    @Override
    public Cofrinho rowMapper(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("rowMapper de Cofrinho pendente da estratégia de carregamento de Usuario.");
    }

    @Override
    public Optional<Cofrinho> findById(Connection conn, Long id) throws DataAccessException {
        String sql = "SELECT " + Colunas.ID.getColuna() + ", "
                               + Colunas.ID_USUARIO_CRIADOR.getColuna() + ", "
                               + Colunas.DATA_CRIACAO.getColuna() + ", "
                               + Colunas.NOME.getColuna() + ", "
                               + Colunas.VALOR_AUTO_DEPOSITO.getColuna() + ", "
                               + Colunas.HAS_AUTO_DEPOSITO.getColuna() +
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
