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
    public enum Colunas {
        ID("id_usuario"),
        NOME("nome"),
        USERNAME("username"),
        SENHA("senha");

        private final String coluna;

        Colunas(String coluna) {
            this.coluna = coluna;
        }

        public String getColuna() {
            return coluna;
        }
    }


    public UsuarioRepository() {
        super("tb_usuario");
    }

    @Override
    public Long save(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException{
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.NOME.getColuna(),     usuario.getNome());
        colunas.put(Colunas.USERNAME.getColuna(), usuario.getUsername());
        colunas.put(Colunas.SENHA.getColuna(),    usuario.getSenhaHash());

        return super.save(conn, this.tabela, colunas);
    }

    @Override
    public int updateSenha(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.SENHA.getColuna(), usuario.getSenhaHash());

        return super.update(conn, this.tabela, colunas, Colunas.ID.getColuna(), usuario.getId());
    }

    @Override
    public int updateNome(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.NOME.getColuna(), usuario.getNome());

        return super.update(conn, this.tabela, colunas, Colunas.ID.getColuna(), usuario.getId());
    }

    @Override
    public int updateUsername(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.USERNAME.getColuna(), usuario.getUsername());

        return super.update(conn, this.tabela, colunas, Colunas.ID.getColuna(), usuario.getId());
    }

    @Override
    public int deleteById(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException{
        return 1;
    }

    @Override
    public int deleteByUsername(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException{
        return 1;
    }

    @Override
    public Optional<Usuario> findById(Connection conn, Usuario usuario) throws IllegalArgumentException,  DataAccessException{
        return Optional.of(new Usuario(null, null, null, null));
    }

    @Override
    public Optional<Usuario> findByUsername(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException {
        String sql  = "SELECT id_usuario, nome, username, senha"+
                      "  FROM tb_usuario"+
                      " WHERE username = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getUsername());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario resultQuery = new Usuario(
                            rs.getLong(Colunas.ID.getColuna()),
                            rs.getString(Colunas.NOME.getColuna()),
                            rs.getString(Colunas.USERNAME.getColuna()),
                            rs.getString(Colunas.SENHA.getColuna())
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
