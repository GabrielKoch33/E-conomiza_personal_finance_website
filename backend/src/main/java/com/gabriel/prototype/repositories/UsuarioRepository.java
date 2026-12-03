package com.gabriel.prototype.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Usuario;
import com.gabriel.prototype.repositories.interfaces.IUsuarioRepository;

public class UsuarioRepository extends RepositorySupport implements IUsuarioRepository {
    public enum ColunasUsuario {
        ID("id_usuario"),
        NOME("nome"),
        USERNAME("username"),
        SENHA("senha");

        private final String coluna;

        ColunasUsuario(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }


    public UsuarioRepository() {
        super(ColunasUsuario.ID.getColuna());
    }

    @Override
    public void save(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException{
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(ColunasUsuario.NOME.getColuna(),     usuario.getNome());
        colunas.put(ColunasUsuario.USERNAME.getColuna(), usuario.getUsername());
        colunas.put(ColunasUsuario.SENHA.getColuna(),    usuario.getSenhaHash());

        super.save(conn, this.tabela, colunas);
    }

    @Override
    public void updateSenha(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(ColunasUsuario.SENHA.getColuna(), usuario.getSenhaHash());

        super.update(conn, this.tabela, colunas, usuario.getId());
    }

    @Override
    public void updateNome(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(ColunasUsuario.NOME.getColuna(), usuario.getNome());

        super.update(conn, this.tabela, colunas, usuario.getId());
    }
    @Override
    public void updateUsername(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(ColunasUsuario.USERNAME.getColuna(), usuario.getUsername());
        super.update(conn, this.tabela, colunas, usuario.getId());
    }

    @Override
    public void deleteById(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException{
    }

    @Override
    public void deleteByUsername(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException{
    }

    @Override
    public Optional<Usuario> findById(Connection conn, Usuario usuario) throws IllegalArgumentException,  DataAccessException{
        return Optional.of(new Usuario(null, null, null, null));
    }

    @Override
    public Optional<Usuario> findByUsername(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException {
        String sql  = "SELECT id_usuario, nome, username, senha" +
                      "  FROM tb_usuarios"+
                      " WHERE username = (?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getUsername());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario resultQuery = new Usuario(
                            rs.getLong(ColunasUsuario.ID.getColuna()),
                            rs.getString(ColunasUsuario.NOME.getColuna()),
                            rs.getString(ColunasUsuario.USERNAME.getColuna()),
                            rs.getString(ColunasUsuario.SENHA.getColuna())
                    );
                    return Optional.of(resultQuery);
                }
                return Optional.empty();
            }
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }
}
