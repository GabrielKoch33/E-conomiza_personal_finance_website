package com.gabriel.economiza.repositories;

import com.gabriel.economiza.exceptions.DataAccessException;
import com.gabriel.economiza.models.TransacaoBase;
import com.gabriel.economiza.repositories.interfaces.ITransacaoRepository;
import com.gabriel.economiza.repositories.interfaces.RowMapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Optional;

public class TransacaoRepository extends RepositorySupport<TransacaoBase> implements ITransacaoRepository, RowMapper<TransacaoBase> {

    private enum Colunas {
        ID("id_transacao"),
        ID_USUARIO("id_usuario"),
        TIPO_TRANSACAO("tipo_transacao"),
        TIPO_OPERACAO("tipo_operacao"),
        DATA_TRANSACAO("data_transacao"),
        VALOR_TRANSACAO("valor_transacao");

        private final String coluna;

        Colunas(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public TransacaoRepository() {
        super("tb_transacao", Colunas.ID.getColuna());
    }

    @Override
    protected Long extractId(TransacaoBase transacao) {
        return transacao.getId();
    }

    @Override
    protected LinkedHashMap<String, Object> objectMapper(TransacaoBase transacao) {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.ID_USUARIO.getColuna(),      transacao.getUsuarioTransacao().getId());
        colunas.put(Colunas.TIPO_TRANSACAO.getColuna(),  transacao.getEnumTipoTransacao());
        colunas.put(Colunas.TIPO_OPERACAO.getColuna(),   transacao.getEnumTipoOperacao());
        colunas.put(Colunas.DATA_TRANSACAO.getColuna(),  transacao.getDataTransacao());
        colunas.put(Colunas.VALOR_TRANSACAO.getColuna(), transacao.getValorTransacao());
        return colunas;
    }

    // TODO: TransacaoBase é abstrata; definir como instanciar o subtipo concreto a partir do ResultSet
    @Override
    public TransacaoBase rowMapper(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("TransacaoBase é abstrata; rowMapper pendente da estratégia de instanciação do subtipo.");
    }

    @Override
    public Optional<TransacaoBase> findById(Connection conn, Long id) throws DataAccessException {
        String sql = "SELECT " + Colunas.ID.getColuna() + ", "
                               + Colunas.ID_USUARIO.getColuna() + ", "
                               + Colunas.TIPO_TRANSACAO.getColuna() + ", "
                               + Colunas.TIPO_OPERACAO.getColuna() + ", "
                               + Colunas.DATA_TRANSACAO.getColuna() + ", "
                               + Colunas.VALOR_TRANSACAO.getColuna() +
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
