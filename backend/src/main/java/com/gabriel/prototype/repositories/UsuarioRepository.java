package com.gabriel.prototype.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Optional;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Usuario;
import com.gabriel.prototype.repositories.interfaces.IUsuarioRepository;
import com.gabriel.prototype.repositories.interfaces.RowMapper;

public class UsuarioRepository extends RepositorySupport<Usuario> implements IUsuarioRepository, RowMapper<Usuario> {
    private enum Colunas {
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
        super("tb_usuario", Colunas.ID.getColuna());
    }

    @Override
    protected LinkedHashMap<String, Object> objectMapper(Usuario usuario) {
        LinkedHashMap<String, Object> colunas = new LinkedHashMap<>();
        colunas.put(Colunas.NOME.getColuna(),     usuario.getNome());
        colunas.put(Colunas.USERNAME.getColuna(), usuario.getUsername());
        colunas.put(Colunas.SENHA.getColuna(),    usuario.getSenha());
        return colunas;
    }

    @Override
    protected Long extractId(Usuario usuario) {
        return usuario.getId();
    }

    @Override
    public Usuario rowMapper(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getLong(Colunas.ID.getColuna()),
                rs.getString(Colunas.NOME.getColuna()),
                rs.getString(Colunas.USERNAME.getColuna()),
                rs.getString(Colunas.SENHA.getColuna())
        );
    }

    @Override
    public Optional<Usuario> findById(Connection conn, Long id) throws DataAccessException {
        return findByColuna(conn, Colunas.ID, id);
    }

    @Override
    public Optional<Usuario> findByUsername(Connection conn, String username) throws DataAccessException {
        return findByColuna(conn, Colunas.USERNAME, username);
    }

    private Optional<Usuario> findByColuna(Connection conn, Colunas coluna, Object valor) throws DataAccessException {
        String sql = "SELECT " + Colunas.ID.getColuna() + ", "
                               + Colunas.NOME.getColuna() + ", "
                               + Colunas.USERNAME.getColuna() + ", "
                               + Colunas.SENHA.getColuna() +
                      " FROM " + this.tabela +
                     " WHERE " + coluna.getColuna() + " = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, valor);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(rowMapper(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    @Override
    public boolean usuarioAlreadyExists(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException {
        if (usuario == null) throw new IllegalArgumentException("O model não pode ser nulo.");


        String sql = " SELECT EXISTS ( "+
                            " SELECT 1 "+
                              " FROM " + this.tabela +
                             " WHERE " + Colunas.USERNAME.getColuna() + " = ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usuario.getUsername());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1);
                }
                return false;
            }
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }
}
