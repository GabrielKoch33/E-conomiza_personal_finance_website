package com.gabriel.prototype.repositories.interfaces;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Functional Interface <br><br>
 * O que são?: Interfaces que possuem apenas um único método abstrato.<br><br>
 * Condições: Um único método abstrato é permitido, porém, podem possuir N métodos concretos (defaults).
 * O compilador é capaz de identificar erros quando usada a anotação mais abaixo usada<br><br>
 * São usadas com lambdas, como eu ainda não sei lambda, fica por isso mesmo.
 * **/
@FunctionalInterface
public interface RowMapper<T> {
    T resultSetMapper(ResultSet rs) throws SQLException;
}
