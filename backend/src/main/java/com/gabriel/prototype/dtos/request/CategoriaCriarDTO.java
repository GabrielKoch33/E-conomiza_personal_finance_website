package com.gabriel.prototype.dtos.request;

import com.gabriel.prototype.exceptions.categoria.NomeCategoriaVazioException;
import com.gabriel.prototype.exceptions.transacao.UsuarioCriadorException;
import com.gabriel.prototype.models.Usuario;

public record CategoriaCriarDTO(String nome, boolean padrao, Usuario usuarioCriador) {

    public CategoriaCriarDTO {
        if (nome == null || nome.isBlank())
            throw new NomeCategoriaVazioException();

        if ((padrao && usuarioCriador != null) || (!padrao && usuarioCriador == null))
            throw new UsuarioCriadorException();
    }
}
