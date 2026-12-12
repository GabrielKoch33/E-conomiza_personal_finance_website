package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Meta;
import com.gabriel.prototype.repositories.interfaces.IMetaRepository;
import com.gabriel.prototype.repositories.interfaces.RowMapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Optional;

public class MetaRepository extends RepositorySupport<Meta> implements IMetaRepository, RowMapper<Meta> {

    private enum Colunas {
        ID("id_meta"),
        ID_COFRINHO("id_cofrinho"),
        VALOR_ALVO("valor_alvo");

        private final String coluna;

        Colunas(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public MetaRepository() {
        super("tb_meta", Colunas.ID.getColuna());
    }

    @Override
    protected Long extractId(Meta meta) {
        return meta.getId();
    }

    @Override
    protected LinkedHashMap<String, Object> objectMapper(Meta meta) {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.ID_COFRINHO.getColuna(), meta.getCofrinho().getId());
        colunas.put(Colunas.VALOR_ALVO.getColuna(),  meta.getValorAlvo());
        return colunas;
    }

    // TODO: definir como obter o Cofrinho completo (ex.: JOIN com tb_cofrinho) para montar Meta
    @Override
    public Meta rowMapper(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("rowMapper de Meta pendente da estratégia de carregamento de Cofrinho.");
    }

    @Override
    public Optional<Meta> findById(Connection conn, Long id) throws DataAccessException {
        String sql = "SELECT " + Colunas.ID.getColuna() + ", "
                               + Colunas.ID_COFRINHO.getColuna() + ", "
                               + Colunas.VALOR_ALVO.getColuna() +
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
