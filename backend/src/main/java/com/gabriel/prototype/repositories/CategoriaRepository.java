package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Categoria;
import com.gabriel.prototype.repositories.interfaces.ICategoriaRepository;
import com.gabriel.prototype.repositories.interfaces.RowMapper;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Optional;

public class CategoriaRepository extends RepositorySupport<Categoria> implements ICategoriaRepository, RowMapper<Categoria> {
    public enum Colunas {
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
        super("tb_categoria");
    }

    @Override
    public Categoria rowMapper(ResultSet rs) throws SQLException {
        return null;
    }
//                new Categoria(
//          rs.getLong(Colunas.ID.getColuna()),
//          rs.getString(Colunas.NOME.getColuna()),
//          rs.getBoolean(Colunas.IS_PADRAO.getColuna()),
//          rs.getObject(Colunas.ID_USUARIO_CRIADOR.getColuna())
//        );

    @Override
    public int save(Connection conn, Categoria categoria) throws IllegalArgumentException, DataAccessException {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.ID.getColuna(),categoria.getId());
        colunas.put(Colunas.NOME.getColuna(),categoria.getNome());
        colunas.put(Colunas.IS_PADRAO.getColuna(),categoria.getIsPadrao());
        colunas.put(Colunas.ID_USUARIO_CRIADOR.getColuna(),categoria.getUsuarioCriador().getId());
        return super.save(conn, colunas);
    }

    @Override
    public int updateNome(Connection conn, Categoria categoria) throws DataAccessException {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.NOME.getColuna(), categoria.getNome());
        return super.update(conn, colunas, Colunas.ID.getColuna(), categoria.getUsuarioCriador().getId());
    }

    @Override
    public int deleteById(Connection conn, Categoria categoria) throws DataAccessException {
        return super.delete(conn, Colunas.ID.getColuna(), categoria.getUsuarioCriador().getId());
    }

    @Override
    public Optional<Categoria> findById(Connection conn, Categoria categoria) throws DataAccessException {
        return Optional.empty();
    }
}
