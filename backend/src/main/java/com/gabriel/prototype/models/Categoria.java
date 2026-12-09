package com.gabriel.prototype.models;

import com.gabriel.prototype.exceptions.categoria.*;
import com.gabriel.prototype.exceptions.transacao.UsuarioCriadorException;

public class Categoria {
    private final Long id;
    private final String  nome;
    private final boolean isPadrao;
    private final Usuario usuarioCriador;

    public Categoria(Long id, String nome, boolean padrao, Usuario usuarioCriador) {
        this.id = id;
        this.isPadrao = padrao;
        if (nome == null || nome.isBlank()) throw new NomeCategoriaVazioException();
        this.nome = nome;
        if ((padrao && usuarioCriador != null) || (!padrao && usuarioCriador == null)) throw new UsuarioCriadorException();
        this.usuarioCriador = usuarioCriador;
    }

    public Long getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public boolean getIsPadrao() {
        return this.isPadrao;
    }

    public Usuario getUsuarioCriador() {
        return this.usuarioCriador;
    }
}
