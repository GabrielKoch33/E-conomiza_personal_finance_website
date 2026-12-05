package com.gabriel.prototype;

import com.gabriel.prototype.dtos.response.UsuarioDadosResponseDTO;
import com.gabriel.prototype.models.Usuario;

/**
 * Variável que pode ser acessada em qualquer parte do código, de prefêrencia no Service;
 * Guarda de forma atualizada o usuário atualmente ativo
 * **/
public class Sessao {
    private static UsuarioDadosResponseDTO usuarioLogado;

    public void setupUsuarioLogado() {

    }

    public UsuarioDadosResponseDTO getUsuarioLogado() {
        return usuarioLogado;
    }
}
