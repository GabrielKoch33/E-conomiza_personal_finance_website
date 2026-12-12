package com.gabriel.prototype.models;

import com.gabriel.prototype.exceptions.categoria.*;
import com.gabriel.prototype.exceptions.transacao.UsuarioCriadorException;

public class Categoria {
    private Long id;
    private String  nome;
    private boolean isPadrao;
    private Usuario usuarioCriador;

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

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPadrao(boolean padrao) {
        isPadrao = padrao;
    }

    public void setUsuarioCriador(Usuario usuarioCriador) {
        this.usuarioCriador = usuarioCriador;
    }
}
