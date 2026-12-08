package com.gabriel.prototype.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Usuario;
import com.gabriel.prototype.repositories.interfaces.IUsuarioRepository;
import com.gabriel.prototype.repositories.interfaces.RowMapper;

public class UsuarioRepository extends RepositorySupport<Usuario> implements IUsuarioRepository, RowMapper<Usuario> {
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
    public Usuario resultSetMapper(ResultSet rs) throws SQLException{
        return new Usuario(
                    rs.getLong(Colunas.ID.getColuna()),
                    rs.getString(Colunas.NOME.getColuna()),
                    rs.getString(Colunas.USERNAME.getColuna()),
                    rs.getString(Colunas.SENHA.getColuna())
                   );
    }

    @Override
    public int save(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException{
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
        return super.delete(conn, this.tabela, Colunas.ID.getColuna(), usuario.getId());
    }

    @Override
    public int deleteByUsername(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException{
        return super.delete(conn, this.tabela, Colunas.USERNAME.getColuna(), usuario.getUsername());
    }

    @Override
    public Optional<Usuario> findById(Connection conn, Usuario usuario) throws IllegalArgumentException,  DataAccessException{
        var colunas = List.of(
                Colunas.ID.getColuna(),
                Colunas.NOME.getColuna(),
                Colunas.USERNAME.getColuna(),
                Colunas.SENHA.getColuna()
        );
        return findBy(conn, this.tabela, colunas, Colunas.ID.getColuna(), usuario.getId());
    }

    @Override
    public Optional<Usuario> findByUsername(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException {
        var colunas = List.of(
                Colunas.ID.getColuna(),
                Colunas.NOME.getColuna(),
                Colunas.USERNAME.getColuna(),
                Colunas.SENHA.getColuna()
        );
        return findBy(conn, this.tabela, colunas, Colunas.USERNAME.getColuna(), usuario.getUsername());
    }
}
