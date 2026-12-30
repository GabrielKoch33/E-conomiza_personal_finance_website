package com.gabriel.economiza.repositories.interfaces;

import com.gabriel.economiza.exceptions.DataAccessException;
import com.gabriel.economiza.models.Categoria;

import java.sql.Connection;
import java.util.List;
import java.util.Optional;

public interface ICategoriaRepository {

    Categoria save(Connection conn, Categoria categoria) throws DataAccessException;

    int update(Connection conn, Categoria categoria) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<Categoria> findById(Connection conn, Long id) throws DataAccessException;

    List<Categoria> listAll(Connection conn, Long id) throws DataAccessException;

    List<Categoria> listAllEspecificCategories(Connection conn, Long id) throws DataAccessException;

    boolean categoryAlreadyExists(Connection conn, Categoria categoria) throws DataAccessException;

}
