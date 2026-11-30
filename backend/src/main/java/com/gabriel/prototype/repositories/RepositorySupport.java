package com.gabriel.prototype.repositories;

import com.gabriel.prototype.database.DBConnectionFactory;
import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.repositories.interfaces.ICrudRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public abstract class RepositorySupport implements ICrudRepository {
    protected final String TABLE_NAME;
    protected final List<String> COLLUMNS;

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
    **/
    @Override
    public void save(String tabela, Map<String, Object> colunas) throws DataAccessException {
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
    @Override
    public void update(String tabela,
                       Map<String, Object> colunas,
                       LinkedHashMap<String, Object> condicoes) throws DataAccessException {
    }

    /**DELETE FROM tb WHERE id = x**/
    @Override
    public void delete(String tabela,
                           Map<String, Object> colunas,
                           LinkedHashMap<String, Object> condicoes) throws DataAccessException {
    }
}
