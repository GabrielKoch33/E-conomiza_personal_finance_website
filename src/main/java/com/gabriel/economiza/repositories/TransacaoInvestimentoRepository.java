package com.gabriel.economiza.repositories;

import com.gabriel.economiza.exceptions.DataAccessException;
import com.gabriel.economiza.models.TransacaoInvestimento;
import com.gabriel.economiza.repositories.interfaces.ITransacaoInvestimentoRepository;
import com.gabriel.economiza.repositories.interfaces.RowMapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Optional;

public class TransacaoInvestimentoRepository extends RepositorySupport<TransacaoInvestimento> implements ITransacaoInvestimentoRepository, RowMapper<TransacaoInvestimento> {

    private enum Colunas {
        ID("id_transacao_investimento"),
        ID_TRANSACAO("id_transacao"),
        TIPO_TRANSACAO("tipo_transacao"),
        TIPO_INVESTIMENTO("tipo_investimento");

        private final String coluna;

        Colunas(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public TransacaoInvestimentoRepository() {
        super("tb_transacao_investimento", Colunas.ID.getColuna());
    }

    @Override
    protected Long extractId(TransacaoInvestimento transacaoInvestimento) {
        return transacaoInvestimento.getIdTransacaoInvestimento();
    }

    @Override
    protected LinkedHashMap<String, Object> objectMapper(TransacaoInvestimento transacaoInvestimento) {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.ID_TRANSACAO.getColuna(),      transacaoInvestimento.getId());
        colunas.put(Colunas.TIPO_TRANSACAO.getColuna(),    transacaoInvestimento.getEnumTipoTransacao());
        colunas.put(Colunas.TIPO_INVESTIMENTO.getColuna(), transacaoInvestimento.getTipoInvestimento());
        return colunas;
    }

    // TODO: TransacaoInvestimento é abstrata; definir como instanciar o subtipo concreto a partir do ResultSet
    @Override
    public TransacaoInvestimento rowMapper(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("TransacaoInvestimento é abstrata; rowMapper pendente da estratégia de instanciação do subtipo.");
    }

    @Override
    public Optional<TransacaoInvestimento> findById(Connection conn, Long id) throws DataAccessException {
        String sql = "SELECT " + Colunas.ID.getColuna() + ", "
                               + Colunas.ID_TRANSACAO.getColuna() + ", "
                               + Colunas.TIPO_TRANSACAO.getColuna() + ", "
                               + Colunas.TIPO_INVESTIMENTO.getColuna() +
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
