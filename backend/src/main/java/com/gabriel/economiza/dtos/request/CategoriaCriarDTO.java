package com.gabriel.economiza.dtos.request;

import com.gabriel.economiza.exceptions.categoria.NomeCategoriaVazioException;
import com.gabriel.economiza.exceptions.transacao.UsuarioCriadorException;
import com.gabriel.economiza.models.Usuario;

public record CategoriaCriarDTO(String nome, boolean padrao, Usuario usuarioCriador) {

    public CategoriaCriarDTO {
        if (nome == null || nome.isBlank())
            throw new NomeCategoriaVazioException();

        if ((padrao && usuarioCriador != null) || (!padrao && usuarioCriador == null))
            throw new UsuarioCriadorException();
    }
}
