package com.gabriel.prototype.services;

import com.gabriel.prototype.database.DBConnectionFactory;
import com.gabriel.prototype.dtos.request.CategoriaCriarDTO;
import com.gabriel.prototype.exceptions.DataAccessException;
import com.gabriel.prototype.exceptions.categoria.CategoriaDuplicadaException;
import com.gabriel.prototype.models.Categoria;
import com.gabriel.prototype.repositories.CategoriaRepository;
import org.springframework.aop.scope.ScopedObject;

import java.sql.Connection;
import java.sql.SQLException;

public class CategoriaService {
    private CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) throws DataAccessException {
        this.categoriaRepository = categoriaRepository;
    }

    public void criarCategoria(CategoriaCriarDTO dto) throws DataAccessException {
        try (Connection conn = DBConnectionFactory.getConnection()) {

            Categoria categoria = new Categoria(
                    null,
                    dto.nome(),
                    dto.padrao(),
                    dto.usuarioCriador()
            );
            if (categoriaRepository.categoryAlreadyExists(conn, categoria)) {
                throw new CategoriaDuplicadaException();
            }
            categoriaRepository.save(conn, categoria);
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    public void excluirCategoriaPorId(Long id) throws DataAccessException {
        try (Connection conn = DBConnectionFactory.getConnection()) {

        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    public void editarNomeCategoria(Long id, String novoNome) throws DataAccessException {
        try (Connection conn = DBConnectionFactory.getConnection()) {

        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    public void listarCategorias(boolean incluiPadrao, Long userId) throws DataAccessException {
        try (Connection conn = DBConnectionFactory.getConnection()) {
            if (incluiPadrao) {
                categoriaRepository.listAll(conn, userId);
            } else {
                categoriaRepository.listAllEspecificCategories(conn, userId);
            }
        }
        catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }
}
