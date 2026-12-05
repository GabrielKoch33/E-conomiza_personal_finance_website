package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;

import java.sql.*;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public abstract class RepositorySupport<T> {
    protected final String tabela;

    protected RepositorySupport (String tabela) {
        this.tabela = tabela;
    }

    protected abstract T resultSetMapper(ResultSet rs) throws SQLException;

    /**
     * @param tabela nome da tabela que os dados serão inseridos;
     * @param colunas String representa as colunas; Object, o seu respectivo valor;
     * @throws IllegalArgumentException caso não venha nenhuma coluna;
     * @throws  DataAccessException caso ocorra algum erro relacionado ao banco de dados
     * @return int revela se houve inserção de registros;
     **/
    protected int save(
            Connection conn,
            String tabela,
            LinkedHashMap<String,Object> colunas
    ) throws IllegalArgumentException, DataAccessException {
        if (colunas.isEmpty()) throw new IllegalArgumentException();

        String insertColunas = String.join(", ", colunas.keySet());

        String placeholders = "?, ".repeat(colunas.size());
        placeholders = placeholders.substring(0, placeholders.length()-2);

        String sql = "INSERT INTO " + tabela + "(" + insertColunas + ")" +
                         " VALUES ("+placeholders+")";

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
            return ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    /**
     * @param conn conexão com banco de dados;
     * @param tabela nome da tabela que os dados serão inseridos;
     * @param colunas String - Coluna; Object - Valor;
     * @param coluna coluna usada como condição
     * @param valor id do usuário que será atualizado;
     * @throws DataAccessException caso ocorra algum erro relacionado ao banco de dados
     **/
    protected int update(
            Connection conn,
            String tabela,
            LinkedHashMap<String, Object> colunas,
            String coluna,
            Object valor
    ) throws IllegalArgumentException, DataAccessException {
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
     * @param coluna coluna usada como condição
     * @param valor valor usado como parâmetro do where;
     * @throws DataAccessException caso ocorra algum erro relacionado ao banco de dados
     **/
    protected int delete(
            Connection conn,
            String tabela,
            String coluna,
            Object valor
    ) throws DataAccessException {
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

    /**
     * @param conn conexão aberta pelo banco
     * @param tabela tabela a ser usada no FROM
     * @param colunas colunas a serem buscadas no SELECT
     * @param coluna coluna usada como condição no WHERE
     * @param valor valor usado como parâmetro do WHERE
     * **/
    protected Optional<T> findBy(
            Connection conn,
            String tabela,
            List<String> colunas,
            String coluna,
            Object valor
    ) throws DataAccessException {
        String placeHoldersSelect = String.join(", ", colunas);
        String sql = "SELECT "+placeHoldersSelect+
                      " FROM "+tabela+
                     " WHERE "+coluna+" = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, valor);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(resultSetMapper(rs));
                }
                return Optional.empty();
            }
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    /**
     * Como muitas tabelas existem apenas via JOINS, findAll fica como método
     * a ser sobrescrito pelas subclasses,
     * Não é abstract, pois Usuário não utiliza desse método.
     * **/
    protected List<T> listAll() {
        return List.of();
    }
}
