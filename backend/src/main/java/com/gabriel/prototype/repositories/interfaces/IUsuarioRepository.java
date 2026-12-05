package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Usuario;

import java.sql.Connection;
import java.util.Optional;


public interface IUsuarioRepository {

    /** A classe não pode lançar exceções checadas que não estejam na interface **/
    Long save(Connection conn, Usuario usuario) throws DataAccessException;

    int updateSenha(Connection conn, Usuario usuario) throws DataAccessException;

    int updateNome(Connection conn, Usuario usuario) throws DataAccessException;

    int updateUsername(Connection conn, Usuario usuario) throws DataAccessException;

    int deleteByUsername(Connection conn, Usuario usuario) throws DataAccessException;

    int deleteById(Connection conn, Usuario usuario) throws DataAccessException;

    Optional<Usuario> findByUsername(Connection conn, Usuario usuario) throws DataAccessException;

    Optional<Usuario> findById(Connection conn, Usuario usuario) throws DataAccessException;
}
