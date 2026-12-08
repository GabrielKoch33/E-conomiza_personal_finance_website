package com.gabriel.prototype;

import com.gabriel.prototype.models.Usuario;
import lombok.Getter;

/**
 * Variável que pode ser acessada em qualquer parte do código, de prefêrencia no Service;
 * Guarda de forma atualizada o usuário atualmente ativo
 * **/
public class Sessao {
    @Getter
    private static Usuario usuarioLogado;

    public static void setupUsuarioLogado(Usuario user) {
        usuarioLogado = user;
    }
}
