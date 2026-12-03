package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Usuario;

import java.sql.Connection;
import java.util.Optional;


public interface IUsuarioRepository {

    /** A classe não pode lançar exceções checadas que não estejam na interface **/
    void save(Connection conn, Usuario usuario) throws DataAccessException;

    /**
     * @param conn conexão do banco aberta pelo service, usada para criar PreparedStatement;
     * @param usuario model enviado pelo service, é dele que vamos extrair os valores;
     * **/
    void updateSenha(Connection conn, Usuario usuario) throws DataAccessException;

    void updateNome(Connection conn, Usuario usuario) throws DataAccessException;

    void updateUsername(Connection conn, Usuario usuario) throws DataAccessException;

    void deleteByUsername(Connection conn, Usuario usuario) throws DataAccessException;

    void deleteById(Connection conn, Usuario usuario) throws DataAccessException;

    Optional<Usuario> findByUsername(Connection conn, Usuario usuario) throws DataAccessException;

    Optional<Usuario> findById(Connection conn, Usuario usuario) throws DataAccessException;
}
