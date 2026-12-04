package com.gabriel.prototype.models;


import com.gabriel.prototype.exceptions.meta.*;

import java.math.BigDecimal;

public class Meta {
    private final Long       id;
    private final BigDecimal valorAlvo;
    private final Cofrinho   cofrinho;

    public Meta (Long id, BigDecimal valorAlvo, Cofrinho cofrinho) {
        this.id = id;
        if (valorAlvo.compareTo(BigDecimal.ZERO) <= 0) throw new ValorAlvoInvalidoException();
        this.valorAlvo = valorAlvo;
        if (cofrinho == null) throw new CofrinhoInexistenteException();
        this.cofrinho  = cofrinho;
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getValorAlvo() {
        return valorAlvo;
    }

    public Cofrinho getCofrinho() {
        return cofrinho;
    }
}
