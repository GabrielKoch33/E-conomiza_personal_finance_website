package com.gabriel.prototype.repositories.interfaces;

import com.gabriel.prototype.database.DBConnectionFactory;
import com.gabriel.prototype.exceptions.DataAccessException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.*;

public interface IRepositorySupport {

    /**
     * @param tabela nome da tabela que os dados serão inseridos;
     * @param colunas String - nome da coluna; Object - Instância;
     **/
    default void save(String tabela, Map<String, Object> colunas) throws DataAccessException {
        if (colunas.isEmpty()) throw new DataAccessException(new SQLException());

        String insertColunas = String.join(", ", colunas.keySet());

        String placeholders = "?, ".repeat(colunas.size());
        placeholders = placeholders.substring(0, placeholders.length()-2);

        String sql = "INSERT INTO " + tabela + "(" + insertColunas + ")" +
                         " VALUES ("+placeholders+")";

        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql))
        {
            int i = 0;
            for (Object valor : colunas.values()) {
                i++;
                // <?> wildcard, aprender mais sobre isso e métodos de enums
                if (valor instanceof Enum<?> e) {
                    ps.setObject(i, e.name(), Types.OTHER);
                    continue;
                }
                ps.setObject(i, valor);
            }
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    /**UPDATE tb SET col1 = x, col2, y WHERE id = z**/
    default void update(String tabela,
                       Map<String, Object> colunas,
                       LinkedHashMap<String, Object> condicoes) throws DataAccessException {
    }

    /**DELETE FROM tb WHERE id = x**/
    default void delete(String tabela,
                       Map<String, Object> colunas,
                       LinkedHashMap<String, Object> condicoes) throws DataAccessException {
    }
}
