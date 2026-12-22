package com.gabriel.economiza.exceptions.cofrinho;

public class UsuarioCriadorInvalidoException extends CofrinhoException {
    public UsuarioCriadorInvalidoException() {
        super("[ERRO] Campo: 'usuário' - Motivo: cofrinhos devem possuir um usuário válido vinculado!");
    }
}
