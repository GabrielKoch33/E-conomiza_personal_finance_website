package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Categoria;
import com.gabriel.prototype.repositories.interfaces.ICategoriaRepository;
import com.gabriel.prototype.repositories.interfaces.RowMapper;

import javax.xml.crypto.Data;
import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;

public class CategoriaRepository extends RepositorySupport<Categoria> implements ICategoriaRepository, RowMapper<Categoria> {
    private enum Colunas {
        ID("id_categoria"),
        NOME("nome"),
        IS_PADRAO("is_padrao"),
        ID_USUARIO_CRIADOR("id_usuario_criador");

        private final String coluna;

        Colunas(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public CategoriaRepository() {
        super("tb_categoria", Colunas.ID.getColuna());
    }

    // arranjar um jeito de buscar o usuário
    @Override
    public Categoria rowMapper(ResultSet rs) throws SQLException {
        new Categoria(
                rs.getLong(Colunas.ID.getColuna()),
                rs.getString(Colunas.NOME.getColuna()),
                rs.getBoolean(Colunas.IS_PADRAO.getColuna()),
                rs.getObject(1)
        );
    }

    @Override
    public LinkedHashMap<String, Object> objectMapper(Categoria categoria) {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.ID.getColuna(), categoria.getId());
        colunas.put(Colunas.NOME.getColuna(), categoria.getNome());
        colunas.put(Colunas.IS_PADRAO.getColuna(), categoria.getIsPadrao());
        colunas.put(Colunas.ID_USUARIO_CRIADOR.getColuna(), categoria.getUsuarioCriador().getId());
        return colunas;
    }

    @Override
    protected Long extractId(Categoria categoria) {
        return categoria.getId();
    }

    @Override
    public Optional<Categoria> findById(Connection conn, Long id) throws DataAccessException {
        String sql = "SELECT " + Colunas.ID.getColuna() + ", "
                               + Colunas.NOME.getColuna() + ", "
                               + Colunas.IS_PADRAO.getColuna() + ", "
                               + Colunas.ID_USUARIO_CRIADOR.getColuna() +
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

    /**
     * Lista todas as categorias [específicas] criadas pelo usuário
     * incluíndo as que são [padrões] do sistema
     * **/
    @Override
    public List<Categoria> listAll(Connection conn, Long id) throws DataAccessException {
        List<Categoria> resultado = new ArrayList();
        String sql = "SELECT " + Colunas.ID.getColuna() + "," +
                                 Colunas.NOME.getColuna() + ", " +
                                 Colunas.IS_PADRAO.getColuna() + ", " +
                                 Colunas.ID_USUARIO_CRIADOR.getColuna() +
                      " FROM " + this.tabela +
                     " WHERE " + Colunas.ID_USUARIO_CRIADOR + " = ?" +
                        " OR " + Colunas.ID_USUARIO_CRIADOR + " IS NULL";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    while (rs.next()) {
                        resultado.add(null);
                    }
                }
            }
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
        return resultado;
    }

    /**
     * Lista somente as categorias [específicas] criadas pelo usuário,
     * ignorando as [padrões] do sistema
     **/
    @Override
    public List<Categoria> listAllEspecificCategories(Connection conn, Long id) throws DataAccessException {
        List<Categoria> resultado = new ArrayList();
        String sql = "SELECT " + Colunas.ID.getColuna() + "," +
                                 Colunas.NOME.getColuna() + ", " +
                                 Colunas.IS_PADRAO.getColuna() + ", " +
                                 Colunas.ID_USUARIO_CRIADOR.getColuna() +
                      " FROM " + this.tabela +
                     " WHERE " + Colunas.ID_USUARIO_CRIADOR + " = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    while (rs.next()) {
                        resultado.add(null);
                    }
                }
            }
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
        return resultado;
    }

    @Override
    public boolean categoryAlreadyExists(Connection conn, Categoria categoria) throws DataAccessException {
        String sql = " SELECT EXISTS ( "+
                              "SELECT " + Colunas.NOME.getColuna() +
                              "  FROM " + this.tabela +
                              " WHERE " + Colunas.NOME.getColuna() + " = ?" +
                                " AND + ( "+ Colunas.ID_USUARIO_CRIADOR.getColuna() + " IS NULL" +
                                 " OR " + Colunas.ID_USUARIO_CRIADOR.getColuna() + " = ?))";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, categoria.getNome());
            ps.setLong(2, categoria.getUsuarioCriador().getId());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1);
                }
                return false;
            }
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }
}
