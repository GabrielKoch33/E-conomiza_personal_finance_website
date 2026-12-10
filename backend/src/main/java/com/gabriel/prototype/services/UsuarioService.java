package com.gabriel.prototype.services;

import com.gabriel.prototype.database.DBConnectionFactory;
import com.gabriel.prototype.dtos.request.UsuarioCadastroRequestDTO;
import com.gabriel.prototype.dtos.request.UsuarioUpdateRequestDTO;
import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.exceptions.EconomizaException;
import com.gabriel.prototype.exceptions.usuario.UsuarioException;
import com.gabriel.prototype.exceptions.usuario.UsuarioNaoEncontradoException;
import com.gabriel.prototype.models.Usuario;
import com.gabriel.prototype.repositories.interfaces.IUsuarioRepository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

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
    public void save(UsuarioCadastroRequestDTO dto) throws UsuarioException, DataAccessException {
        try (Connection conn = DBConnectionFactory.getConnection()) {
            Usuario usuario = new Usuario(null, dto.nome(), dto.username(), dto.senha());
            usuarioRepository.save(conn, usuario);
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
        catch (EconomizaException e) {
            throw new UsuarioException(e.getMessage());
        }
    }

    public void update(UsuarioUpdateRequestDTO dto) throws UsuarioException, DataAccessException  {
        try (Connection conn = DBConnectionFactory.getConnection()) {
            Usuario usuario = usuarioRepository.findById(conn, dto.id())
                                               .orElseThrow(() -> new UsuarioNaoEncontradoException());

            String nome     = dto.nome();
            String username = dto.username();
            String senha    = dto.senha();
            if (nome != null) usuario.setNome(nome);
            if (username != null) usuario.setUsername(username);
            if (senha != null) usuario.setSenha(senha);
            //usuarioRepository.update(conn, id, );
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
        catch (EconomizaException e) {
            throw new UsuarioException(e.getMessage());
        }
    }
}
