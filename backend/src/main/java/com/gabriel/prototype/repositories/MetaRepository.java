package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Meta;
import com.gabriel.prototype.repositories.interfaces.IMetaRepository;

import java.sql.Connection;
import java.util.Optional;

public class MetaRepository extends RepositorySupport implements IMetaRepository {

    public enum ColunasMeta {
        ID("id_meta"),
        ID_COFRINHO("id_cofrinho"),
        VALOR_ALVO("valor_alvo");

        private final String coluna;

        ColunasMeta(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public MetaRepository() {
        super("tb_meta");
    }

    @Override
    public Long save(Connection conn, Meta meta) throws DataAccessException {
        return 0L;
    }

    @Override
    public int update(Connection conn, Meta meta) throws DataAccessException {
        return 0;
    }

    @Override
    public int deleteById(Connection conn, Meta meta) throws DataAccessException {
        return 0;
    }

    @Override
    public Optional<Meta> findById(Connection conn, Meta meta) throws DataAccessException {
        return Optional.empty();
    }
}
