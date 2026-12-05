package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Categoria;
import com.gabriel.prototype.repositories.interfaces.ICategoriaRepository;

import java.sql.Connection;
import java.util.Optional;

public class CategoriaRepository extends RepositorySupport implements ICategoriaRepository {

    public enum ColunasCategoria {
        ID("id_categoria"),
        NOME("nome"),
        IS_PADRAO("is_padrao"),
        ID_USUARIO_CRIADOR("id_usuario_criador");

        private final String coluna;

        ColunasCategoria(String coluna) {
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
    public Long save(Connection conn, Categoria categoria) throws DataAccessException {
        return 0L;
    }

    @Override
    public int update(Connection conn, Categoria categoria) throws DataAccessException {
        return 0;
    }

    @Override
    public int deleteById(Connection conn, Categoria categoria) throws DataAccessException {
        return 0;
    }

    @Override
    public Optional<Categoria> findById(Connection conn, Categoria categoria) throws DataAccessException {
        return Optional.empty();
    }
}
