package com.gabriel.prototype.dtos.request;

import com.gabriel.prototype.exceptions.usuario.NomeUsuarioInvalidoException;
import com.gabriel.prototype.exceptions.usuario.SenhaFracaException;
import com.gabriel.prototype.exceptions.usuario.UsernameInvalidoException;

public record UsuarioCadastroRequestDTO(String nome, String username, String senha) {

    public UsuarioCadastroRequestDTO {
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
