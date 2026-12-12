package com.gabriel.prototype.services;

import com.gabriel.prototype.database.DBConnectionFactory;
import com.gabriel.prototype.dtos.request.UsuarioCadastroRequestDTO;
import com.gabriel.prototype.dtos.request.UsuarioLoginRequestDTO;
import com.gabriel.prototype.dtos.request.UsuarioUpdateRequestDTO;
import com.gabriel.prototype.dtos.response.UsuarioResponseDTO;
import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.exceptions.EconomizaException;
import com.gabriel.prototype.exceptions.usuario.UsuarioException;
import com.gabriel.prototype.exceptions.usuario.UsuarioNaoEncontradoException;
import com.gabriel.prototype.models.Usuario;
import com.gabriel.prototype.repositories.interfaces.IUsuarioRepository;

import java.sql.Connection;
import java.sql.SQLException;

public class UsuarioService {
    private final IUsuarioRepository usuarioRepository;

    public UsuarioService(IUsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public void cadastrarUsuario(UsuarioCadastroRequestDTO dto) throws UsuarioException, DataAccessException {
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

    public UsuarioResponseDTO atualizarDadosUsuario(UsuarioUpdateRequestDTO dto) throws UsuarioException, DataAccessException  {
        try (Connection conn = DBConnectionFactory.getConnection()) {
            Usuario usuario = usuarioRepository.findById(conn, dto.id())
                                               .orElseThrow(() -> new UsuarioNaoEncontradoException());

            String nome     = dto.nome();
            String username = dto.username();
            String senha    = dto.senha();
            if (nome != null) usuario.setNome(nome);
            if (username != null) usuario.setUsername(username);
            if (senha != null) usuario.setSenha(senha);
            usuarioRepository.update(conn, usuario);

            return new UsuarioResponseDTO(
                    usuario.getNome(),
                    usuario.getUsername()
            );
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
        catch (EconomizaException e) {
            throw new UsuarioException(e.getMessage());
        }
    }

    public boolean excluirConta(Long id) throws DataAccessException {
        try (Connection conn = DBConnectionFactory.getConnection()) {
            return (usuarioRepository.deleteById(conn, id) >= 1); // caso n encontre o id retorna 0 (usuario não encontrado)
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    public Usuario logar(UsuarioLoginRequestDTO dto) throws DataAccessException {
        try (Connection conn = DBConnectionFactory.getConnection()) {
            Usuario usuario = usuarioRepository.findByUsername(conn, dto.username())
                                               .orElse(null);

            if (usuario != null && usuario.getSenha().equals(dto.senha())) {
                return usuario;
            } else {
                return null;
            }

        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }
}
