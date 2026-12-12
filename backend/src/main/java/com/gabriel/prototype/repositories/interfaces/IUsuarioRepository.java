package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Usuario;

import java.sql.Connection;
import java.util.Optional;


public interface IUsuarioRepository {

    /** A classe não pode lançar exceções checadas que não estejam na interface **/
    Usuario save(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException;

    int update(Connection conn, Usuario usuario) throws IllegalArgumentException, DataAccessException;

    int deleteById(Connection conn, Long id) throws IllegalArgumentException, DataAccessException;

    Optional<Usuario> findByUsername(Connection conn, String username) throws DataAccessException;

    Optional<Usuario> findById(Connection conn, Long id) throws DataAccessException;

    boolean usuarioAlreadyExists(Connection conn, Usuario usuario) throws DataAccessException;
}
