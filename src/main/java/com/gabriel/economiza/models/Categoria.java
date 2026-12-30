package com.gabriel.economiza.models;

import com.gabriel.economiza.exceptions.categoria.NomeCategoriaVazioException;
import com.gabriel.economiza.exceptions.transacao.UsuarioCriadorException;
import lombok.Getter;

@Getter
public class Categoria {
    private Long id;
    private String nome;
    private boolean isPadrao;
    private Usuario usuarioCriador;

    public Categoria(Long id, String nome, boolean padrao, Usuario usuarioCriador) {
        setId(id);
        setPadrao(padrao);
        setNome(nome);
        setUsuarioCriador(usuarioCriador);
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new NomeCategoriaVazioException();
        this.nome = nome;
    }

    public void setPadrao(boolean padrao) {
        this.isPadrao = padrao;
    }

    public void setUsuarioCriador(Usuario usuarioCriador) {
        if ((this.isPadrao && usuarioCriador != null) || (!this.isPadrao && usuarioCriador == null)) {
            throw new UsuarioCriadorException();
        }
        this.usuarioCriador = usuarioCriador;
    }
}
