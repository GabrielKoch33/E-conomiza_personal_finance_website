package com.gabriel.prototype.dtos.request;

import com.gabriel.prototype.exceptions.usuario.SenhaFracaException;
import com.gabriel.prototype.exceptions.usuario.UsernameInvalidoException;

public record UsuarioLoginRequestDTO(String username, String senha) {

    public UsuarioLoginRequestDTO {
        if (username == null || username.isBlank() || username.length() > 30) throw new UsernameInvalidoException();

        if (senha == null || senha.isBlank() || senha.length() < 6) throw new SenhaFracaException();
    }
}
