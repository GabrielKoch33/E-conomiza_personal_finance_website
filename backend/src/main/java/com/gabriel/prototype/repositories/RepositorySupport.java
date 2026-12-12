package com.gabriel.prototype.repositories;

import com.gabriel.prototype.exceptions.DataAccessException;

import java.sql.*;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public abstract class RepositorySupport<T> {
    protected final String tabela;
    protected final String primaryKey;

    protected RepositorySupport(String tabela, String primaryKey) {
        this.tabela = tabela;
        this.primaryKey = primaryKey;
    }

    protected abstract Long extractId(T model);

    protected abstract T rowMapper(ResultSet rs) throws SQLException;

    protected abstract LinkedHashMap<String, Object> objectMapper(T model);

    public abstract Optional<T> findById(Connection conn, Long id) throws DataAccessException;

    protected List<T> listAll(Connection conn, Long id) throws DataAccessException {
        return List.of();
    }

    private void preencherParametros(PreparedStatement ps, Iterable<Object> valores) throws SQLException {
        int i = 0;
        for (Object valor : valores) {
            i++;
            if (valor instanceof Enum<?> e) {
                ps.setObject(i, e.name(), Types.OTHER);
            } else {
                ps.setObject(i, valor);
            }
        }
    }

    /**
     * @param conn conexão com o banco de dados;
     * @param model entidade que será persistida;
     * @throws IllegalArgumentException caso o model seja nulo ou não possua colunas;
     * @throws DataAccessException caso ocorra algum erro relacionado ao banco de dados;
     * @return entidade persistida retornada pelo banco;
     **/
    public T save(
            Connection conn,
            T model
    ) throws IllegalArgumentException, DataAccessException {
        if (model == null) throw new IllegalArgumentException("O model não pode ser nulo.");

        LinkedHashMap<String, Object> colunas = objectMapper(model);
        if (colunas == null || colunas.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma coluna mapeada para inserção.");
        }

        String insertColunas = String.join(", ", colunas.keySet());
        String placeholders = colunas.keySet().stream()
                                     .map(c -> "?")
                                     .collect(Collectors.joining(", "));

        String sql = "INSERT INTO " + this.tabela + " (" + insertColunas + ")" +
                         " VALUES (" + placeholders + ")" +
                      " RETURNING *";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            preencherParametros(ps, colunas.values());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rowMapper(rs);
                }
                throw new SQLException("Nenhum registro retornado após inserção em " + this.tabela);
            }
        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    /**
     * @param conn conexão com banco de dados;
     * @param model entidade com os dados atualizados e seu identificador;
     * @throws IllegalArgumentException caso o model, o id ou as colunas sejam nulos/vazios;
     * @throws DataAccessException caso ocorra algum erro relacionado ao banco de dados;
     * @return quantidade de registros afetados;
     **/
    public int update(
            Connection conn,
            T model
    ) throws IllegalArgumentException, DataAccessException {
        if (model == null) throw new IllegalArgumentException("O model não pode ser nulo.");

        Long id = extractId(model);
        if (id == null) throw new IllegalArgumentException("O ID não pode ser nulo para atualização.");

        LinkedHashMap<String, Object> colunas = objectMapper(model);
        if (colunas == null || colunas.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma coluna mapeada para atualização.");
        }

        String placeHoldersUpdate = colunas.keySet().stream()
                                               .map(c -> c + " = ?")
                                               .collect(Collectors.joining(", "));

        String sql = "UPDATE " + this.tabela +
                       " SET " + placeHoldersUpdate +
                     " WHERE " + this.primaryKey + " = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            preencherParametros(ps, colunas.values());
            ps.setObject(colunas.size() + 1, id);

            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    /**
     * @param conn conexão aberta pelo service;
     * @param id identificador do registro que será removido;
     * @throws IllegalArgumentException caso o id seja nulo;
     * @throws DataAccessException caso ocorra algum erro relacionado ao banco de dados;
     * @return quantidade de registros removidos;
     **/
    public int deleteById(
            Connection conn,
            Long id
    ) throws IllegalArgumentException, DataAccessException {
        if (id == null) throw new IllegalArgumentException("O ID não pode ser nulo para exclusão.");

        String sql = "DELETE FROM " + this.tabela +
                          " WHERE " + this.primaryKey + " = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }
}
