package com.gabriel.prototype.repositories;

import com.gabriel.prototype.database.DBConnectionFactory;
import com.gabriel.prototype.exceptions.DataAccessException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class RepositorySupport {
    protected final String TABLE_NAME;
    protected final List<String> COLLUMNS;
    protected static final int s;

    public String getTableName() {
        return this.TABLE_NAME;
    }

    public List<String> getColumns() {
        return List.copyOf(COLLUMNS);
    }

    protected RepositorySupport(String tabela, String... colunas) {
        this.TABLE_NAME = tabela;
        this.COLLUMNS   = List.of(colunas);
    }

    /**
    * @param tabela nome da tabela que os dados serão inseridos;
    * @param colunas String - nome da coluna; Object - Instância;
    * @return void service caso não receber uma exceção retorna true;
    **/
    public void save(String tabela, Map<String, Object> colunas) throws DataAccessException {
        if (colunas.isEmpty()) return;

        String insertColunas = String.join(", ", colunas.keySet());

        String placeholders = "?, ".repeat(colunas.size());
        placeholders = placeholders.substring(0, placeholders.length()-2);

        String sql = "INSERT INTO " + tabela + "(" + insertColunas + ")" +
                          "VALUES ("+placeholders+")";

        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql))
        {
            int i = 1;
            for (Object valor : colunas.values()) {
                // <?> wildcard, aprender mais sobre isso e métodos de enums
                if (valor instanceof Enum<?> e) {
                    ps.setObject(i, e.name(), Types.OTHER);
                    i++;
                    continue;
                }
                ps.setObject(i, valor);
                i++;
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    /**UPDATE tb SET col1 = x, col2, y WHERE id = z**/
    public int update(Long id) throws DataAccessException {
        return 0;
    };

    /**DELETE FROM tb WHERE id = x**/
    public int deleteById(Long id) throws DataAccessException {
        return 0;
    };

}
