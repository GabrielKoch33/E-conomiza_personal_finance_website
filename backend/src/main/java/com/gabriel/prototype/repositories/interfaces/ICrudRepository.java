package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public interface ICrudRepository<T> {

    /**SELECT nome, user_name FROM... WHERE id = x**/
    Optional<T> findById(Long id) throws DataAccessException;

    /**SELECT * FROM**/
    List<T> listAll() throws DataAccessException;
}
