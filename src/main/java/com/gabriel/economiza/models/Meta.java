package com.gabriel.economiza.models;

import com.gabriel.economiza.exceptions.meta.CofrinhoInexistenteException;
import com.gabriel.economiza.exceptions.meta.ValorAlvoInvalidoException;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class Meta {
    private Long id;
    private BigDecimal valorAlvo;
    private Cofrinho cofrinho;

    public Meta(Long id, BigDecimal valorAlvo, Cofrinho cofrinho) {
        setId(id);
        setValorAlvo(valorAlvo);
        setCofrinho(cofrinho);
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setValorAlvo(BigDecimal valorAlvo) {
        if (valorAlvo == null || valorAlvo.compareTo(BigDecimal.ZERO) <= 0) throw new ValorAlvoInvalidoException();
        this.valorAlvo = valorAlvo;
    }

    public void setCofrinho(Cofrinho cofrinho) {
        if (cofrinho == null) throw new CofrinhoInexistenteException();
        this.cofrinho = cofrinho;
    }
}
