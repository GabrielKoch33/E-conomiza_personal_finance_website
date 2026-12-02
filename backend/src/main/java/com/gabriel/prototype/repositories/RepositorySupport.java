package com.gabriel.prototype.repositories;

import com.gabriel.prototype.database.DBConnectionFactory;
import com.gabriel.prototype.exceptions.DataAccessException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Por limitações/falta de intuitividade da CLI, consultas complexas em SELECT ou DELETES de múltiplos registros não serão permitidos
 * Tal funcionalidade fica para o website por ser exibido para o usuário os campos e operadores pré-definidos
 * Por recordação, esse era o corpo de um DELETE com condição
 *     protected void delete(String tabela,
 *                           Map<String, Object> colunas,
 *                           Map<String, Object> condicoes) throws DataAccessException {
 *     }
 * **/
public abstract class RepositorySupport {
    protected final String tabela;

    protected RepositorySupport (String tabela) {
        this.tabela = tabela;
    }

    /**
     * @param tabela nome da tabela que os dados serão inseridos;
     * @param colunas String representa as colunas; Object, o seu respectivo valor;
     * @throws IllegalArgumentException caso não venha nenhuma coluna;
     * @throws  DataAccessException caso ocorra algum erro relacionado ao banco de dados
     **/
    protected void save(String tabela,
                        Map<String,Object> colunas) throws IllegalArgumentException, DataAccessException {
        if (colunas.isEmpty()) throw new IllegalArgumentException();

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

    /**
     * @param tabela nome da tabela que os dados serão inseridos;
     * @param colunas String - Coluna; Object - Valor;
     * @param idUsuario id do usuário que será atualizado;
     * @throws DataAccessException caso ocorra algum erro relacionado ao banco de dados
     **/
    protected void update(String tabela,
                          Map<String, Object> colunas,
                          Long idUsuario) throws IllegalArgumentException, DataAccessException {
        if (colunas.isEmpty()) throw new IllegalArgumentException();

        String updateColunas = colunas.keySet().stream()
                                               .map(c -> c + " = ?")
                                               .collect(Collectors.joining(", "));

        String sql = "UPDATE "+ tabela+
                       " SET "+ updateColunas;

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


    /**
     * @param tabela nome da tabela que os dados serão inseridos;
     * @param idUsuario id do usuário que será deletado;
     * @throws DataAccessException caso ocorra algum erro relacionado ao banco de dados
     **/
    protected void delete(String tabela,
                          Long idUsuario) throws DataAccessException {
    }
}
