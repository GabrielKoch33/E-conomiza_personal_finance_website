package com.gabriel.prototype.repositories;

import com.gabriel.prototype.database.DBConnectionFactory;
import com.gabriel.prototype.exceptions.DataAccessException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class RepositorySupport {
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

    /*
    * @param tabela: nome da tabela que os dados serão inseridos
    * @param colunas: String - nome da coluna; Object - Instância
    * Returns: void
    * */
    public void save(String tabela, Map<String, Object> colunas) throws DataAccessException {
        String insert_colunas = String.join(", ", colunas.keySet());
        String insert_valores = colunas.keySet().stream()
                                                .map(String :: valueOf)
                                                .collect(Collectors.joining(", "));
        // substituir por string builder qauando voltar
        String sql = "INSERT INTO "+tabela+"("+insert_colunas+")" +
                     "     VALUES ("+insert_valores+")";


        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql); )
        {
            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getSenhaHash());
            ps.setString(3, usuario.getUsername());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    };

    /**UPDATE tb SET col1 = x, col2, y WHERE id = z**/
    public int update(Long id) throws DataAccessException {
        return 0;
    };

    /**DELETE FROM tb WHERE id = x**/
    public int deleteById(Long id) throws DataAccessException {
        return 0;
    };

}
