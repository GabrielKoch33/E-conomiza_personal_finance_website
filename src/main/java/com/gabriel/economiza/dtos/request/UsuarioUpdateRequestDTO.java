package com.gabriel.economiza.dtos.request;

import com.gabriel.economiza.exceptions.usuario.NomeUsuarioInvalidoException;
import com.gabriel.economiza.exceptions.usuario.SenhaFracaException;
import com.gabriel.economiza.exceptions.usuario.UsernameInvalidoException;

public record UsuarioUpdateRequestDTO(Long id, String nome, String username, String senha) {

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
