package com.gabriel.prototype.models;

import com.gabriel.prototype.exceptions.usuario.*;

public class Usuario {
    private Long   id;
    private String nome ;
    private String username;
    private String senha;

    public Usuario (Long id, String nome, String username, String senha) {
        this.id = id;
        setNome(nome);
        setUsername(username);
        setSenha(senha);
    }

    public Long getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public String getUsername() {
        return this.username;
    }

    public String getSenha() {
        return this.senha;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new NomeUsuarioInvalidoException();
        this.nome = nome;
    }

    public void setUsername(String username) {
        if (username == null || username.isBlank() || username.length() > 30) throw new UsernameInvalidoException();
        this.username = username;
    }

    public void setSenha(String senha) {
        if (senha == null || senha.isBlank() || senha.length() < 6) throw new SenhaFracaException();
        this.senha = senha;
    }
}
