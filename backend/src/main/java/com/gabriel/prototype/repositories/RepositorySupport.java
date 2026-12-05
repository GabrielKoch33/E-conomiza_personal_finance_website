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
     * @return Long id gerado pelo banco;
     **/
    protected Long save(Connection conn,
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
            return (long) 10; // REMOVER DEPOIS

        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    /**
     * @param tabela nome da tabela que os dados serão inseridos;
     * @param colunas String - Coluna; Object - Valor;
     * @param valor id do usuário que será atualizado;
     * @param conn
     * @throws DataAccessException caso ocorra algum erro relacionado ao banco de dados
     **/
    protected int update(Connection conn,
                         String tabela,
                         LinkedHashMap<String, Object> colunas,
                         String coluna,
                         Object valor) throws IllegalArgumentException, DataAccessException
    {
        if (colunas.isEmpty()) throw new IllegalArgumentException();

        String placeHoldersUpdate = colunas.keySet().stream()
                                               .map(c -> c + " = ?")
                                               .collect(Collectors.joining(", "));

        String sql = "UPDATE "+tabela+
                       " SET "+placeHoldersUpdate+
                     " WHERE "+coluna+" = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql))
        {
            int i = 0;
            for (Object valorUpdate : colunas.values()) {
                i++;
                if (valorUpdate instanceof Enum<?> e) {
                    ps.setObject(i, e.name(), Types.OTHER);
                    continue;
                }
                ps.setObject(i, valorUpdate);
            }
            ps.setObject(i+1, valor); // seta o id no WHERE

            return ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }


    /**
     * @param conn conexão aberta pelo service;
     * @param tabela nome da tabela que os dados serão inseridos;
     * @param valor valor usado como parâmetro do where;
     * @param coluna coluna usada como condição
     * @throws DataAccessException caso ocorra algum erro relacionado ao banco de dados
     **/
    protected int delete(Connection conn,
                         String tabela,
                         String coluna,
                         Object valor) throws DataAccessException
    {
        String sql = "DELETE FROM "+tabela+
                          " WHERE "+coluna+" = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setObject(1, valor);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    //implementar por último
    //protected abstract Optional<Usuario> findById(Connection conn, Usuario usuario) throws DataAccessException;
}
