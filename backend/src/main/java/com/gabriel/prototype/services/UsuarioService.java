package com.gabriel.prototype.services;

import com.gabriel.prototype.database.DBConnectionFactory;
import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Usuario;
import com.gabriel.prototype.repositories.UsuarioRepository;
import com.gabriel.prototype.repositories.interfaces.IUsuarioRepository;

import java.sql.Connection;
import java.sql.SQLException;

public class UsuarioService {
    private final IUsuarioRepository usuarioRepository;

    public UsuarioService(IUsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Abrir a connection no Service permite que caso ocorra erro em alguma das operações, seja possível dar rollback
     * Isso é muito importante em situações de manipulação de múltiplas tabelas.
     * Meramente exemplo
     * **/
    public void salvar() throws DataAccessException {
        try (Connection conn = DBConnectionFactory.getConnection()) {
            usuarioRepository.save(conn, new Usuario(null, "gab", "abc", "333"));
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }

    }
}
