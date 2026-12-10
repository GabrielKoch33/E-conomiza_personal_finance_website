package com.gabriel.prototype.dtos.request;

import com.gabriel.prototype.exceptions.usuario.NomeUsuarioInvalidoException;
import com.gabriel.prototype.exceptions.usuario.SenhaFracaException;
import com.gabriel.prototype.exceptions.usuario.UsernameInvalidoException;

import java.util.Optional;

public record UsuarioUpdateRequestDTO(Long id, String nome, String username, String senha) {
    /**
     * Construtor compacto >>
     * Faz as atribuições de this.nome = nome ao fim do código, não sendo necessário fazer manualmente.
     * **/
    public UsuarioUpdateRequestDTO {
        if (nome != null && nome.isBlank()) {
            throw new NomeUsuarioInvalidoException();
        }
        if (username != null && (username.isBlank() || username.length() > 30)) {
            throw new UsernameInvalidoException();
        }
        if (senha != null && (senha.isBlank() || senha.length() < 6)) {
            throw new SenhaFracaException();
        }
    }
}
