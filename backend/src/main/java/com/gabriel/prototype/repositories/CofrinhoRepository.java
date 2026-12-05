package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Cofrinho;
import com.gabriel.prototype.repositories.interfaces.ICofrinhoRepository;

import java.sql.Connection;
import java.util.Optional;

public class CofrinhoRepository extends RepositorySupport implements ICofrinhoRepository {

    public enum ColunasCofrinho {
        ID("id_cofrinho"),
        ID_USUARIO_CRIADOR("id_usuario_criador"),
        DATA_CRIACAO("data_criacao"),
        NOME("nome"),
        VALOR_AUTO_DEPOSITO("valor_auto_deposito"),
        HAS_AUTO_DEPOSITO("has_auto_deposito");

        private final String coluna;

        ColunasCofrinho(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }

    public CofrinhoRepository() {
        super("tb_cofrinho");
    }

    @Override
    public Long save(Connection conn, Cofrinho cofrinho) throws DataAccessException {
        return 0L;
    }

    @Override
    public int update(Connection conn, Cofrinho cofrinho) throws DataAccessException {
        return 0;
    }

    @Override
    public int deleteById(Connection conn, Cofrinho cofrinho) throws DataAccessException {
        return 0;
    }

    @Override
    public Optional<Cofrinho> findById(Connection conn, Cofrinho cofrinho) throws DataAccessException {
        return Optional.empty();
    }
}
