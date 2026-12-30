package com.gabriel.economiza.models;

import com.gabriel.economiza.exceptions.usuario.NomeUsuarioInvalidoException;
import com.gabriel.economiza.exceptions.usuario.SenhaFracaException;
import com.gabriel.economiza.exceptions.usuario.UsernameInvalidoException;
import lombok.Getter;

@Getter
public class Usuario {
    private Long id;
    private String nome;
    private String username;
    private String senha;

    public Usuario(Long id, String nome, String username, String senha) {
        setId(id);
        setNome(nome);
        setUsername(username);
        setSenha(senha);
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
