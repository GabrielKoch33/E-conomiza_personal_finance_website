package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Usuario;

import java.util.Optional;

public interface IUsuarioRepository {

    /** A classe não pode lançar exceções checadas que não estejam na interface **/
    void save(Usuario usuario) throws DataAccessException;

    void update(Usuario usuario) throws DataAccessException;

    void delete(Usuario usuario) throws DataAccessException;

    Optional<Usuario> findByUsername(Usuario usuario) throws DataAccessException;

    Optional<Usuario> findById(Usuario usuario) throws DataAccessException;
}
