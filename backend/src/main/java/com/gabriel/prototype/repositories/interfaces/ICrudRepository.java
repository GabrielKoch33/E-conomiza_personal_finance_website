package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.exceptions.DataAccessException;

import java.util.*;

public interface ICrudRepository {

    void save (String tabela, Map<String, Object> colunas) throws DataAccessException;

    void update (String tabela,
                 Map<String, Object> colunas,
                 LinkedHashMap<String, Object> condicoes) throws DataAccessException;

    void delete (String tabela,
                 Map<String, Object> colunas,
                 LinkedHashMap<String, Object> condicoes) throws DataAccessException;
}
