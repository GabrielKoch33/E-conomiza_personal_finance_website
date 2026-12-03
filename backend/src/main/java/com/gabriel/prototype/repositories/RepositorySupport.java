package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.models.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * TODO:
 * criar de forma sequencial (SEM PULAR DE GALHO EM GALHO) os DML dessa classe
 * depois eu avanço para as específicas.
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
    protected void save(Connection conn,
                        String tabela,
                        LinkedHashMap<String,Object> colunas) throws IllegalArgumentException, DataAccessException
    {
        if (colunas.isEmpty()) throw new IllegalArgumentException();

        String insertColunas = String.join(", ", colunas.keySet());

        String placeholders = "?, ".repeat(colunas.size());
        placeholders = placeholders.substring(0, placeholders.length()-2);

        String sql = "INSERT INTO " + tabela + "(" + insertColunas + ")" +
                         " VALUES ("+placeholders+")";

        // <?> wildcard, aprender mais sobre isso e métodos de enums
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            int i = 0;
            for (Object valor : colunas.values()) {
                i++;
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
    protected void update(Connection conn,
                          String tabela,
                          LinkedHashMap<String, Object> colunas,
                          String colunaId,
                          Long idUsuario) throws IllegalArgumentException, DataAccessException
    {
        if (colunas.isEmpty()) throw new IllegalArgumentException();

        String placeHoldersUpdate = colunas.keySet().stream()
                                               .map(c -> c + " = ?")
                                               .collect(Collectors.joining(", "));

        String sql = "UPDATE "+tabela+
                       " SET "+placeHoldersUpdate+
                     " WHERE "+colunaId+" = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql))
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
    protected void delete(Connection conn,
                          String tabela,
                          Long idUsuario) throws DataAccessException
    {

    }

    //implementar por último
    protected abstract Optional<Usuario> findById(Connection conn, Usuario usuario) throws DataAccessException;
}
