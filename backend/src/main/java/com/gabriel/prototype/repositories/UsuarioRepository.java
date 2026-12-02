package com.gabriel.prototype.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import com.gabriel.prototype.database.DBConnectionFactory;
import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Usuario;
import com.gabriel.prototype.repositories.interfaces.IUsuarioRepository;

/**
 * TODO: passar conn via parametro, o service que deve cuidar do inicio e fim da transacao
 * TODO: terminar métodos específicos dessa classe, aprender collections
 * **/
public class UsuarioRepository extends RepositorySupport implements IUsuarioRepository {

    public UsuarioRepository() {
        super("tb_usuario");
    }

    private Map<String, Object> buildColunas(Usuario usuario, boolean isInsert) {
        Map<String, Object> colunas = new LinkedHashMap<>();
        if (!isInsert) {
            colunas.put("id_usuario", usuario.getId());
        }
        colunas.put("nome", usuario.getNome());
        colunas.put("username", usuario.getUsername());
        colunas.put("senha", usuario.getSenhaHash());
        return Collections.unmodifiableMap(colunas); // retorna uma cópia que preserva a ordem da linkedHashMap<>()
    }

    @Override
    public void save(Usuario usuario) throws IllegalArgumentException, DataAccessException{
        super.save(this.tabela, this.buildColunas(usuario, true));
    }

    @Override
    public void update(Usuario usuario) throws DataAccessException {
        super.update(this.tabela, this.buildColunas(usuario, true), usuario.getId());
    }

    @Override
    public void delete(Usuario usuario) throws DataAccessException{
        super.delete(this.tabela, usuario.getId());
    }

    @Override
    public Optional<Usuario> findById(Usuario usuario) throws DataAccessException{
        return Optional.of(new Usuario(2L, "jjj", "jjjjd", "12er"));
    }

    @Override
    public Optional<Usuario> findByUsername(Usuario usuario) throws DataAccessException {
        String sql  = "SELECT id_usuario, nome, username, senha" +
                      "  FROM tb_usuarios"+
                      " WHERE username = (?)";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getUsername());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario resultQuery = new Usuario(
                            rs.getLong("id_usuario"),
                            rs.getString("nome"),
                            rs.getString("username"),
                            rs.getString("senha")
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
