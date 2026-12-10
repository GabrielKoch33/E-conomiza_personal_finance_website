package com.gabriel.prototype.exceptions.usuario;

public class UsuarioNaoEncontradoException extends UsuarioException {
    public UsuarioNaoEncontradoException() {
        super("[ERRO] Campo: 'id' - Motivo: Usuário não existe na base de dados!");
    }
}
