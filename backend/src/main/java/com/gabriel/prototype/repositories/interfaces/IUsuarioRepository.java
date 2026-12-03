package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Usuario;

import java.sql.Connection;
import java.util.Optional;

public interface IUsuarioRepository {

    /** A classe não pode lançar exceções checadas que não estejam na interface **/
    void save(Connection conn, Usuario usuario) throws DataAccessException;

    void update(Connection conn, Usuario usuario) throws DataAccessException;

    void delete(Connection conn, Usuario usuario) throws DataAccessException;

    Optional<Usuario> findByUsername(Connection conn, Usuario usuario) throws DataAccessException;

    Optional<Usuario> findById(Connection conn, Usuario usuario) throws DataAccessException;
}
