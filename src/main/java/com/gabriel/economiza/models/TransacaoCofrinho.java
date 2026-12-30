package com.gabriel.economiza.models;

import com.gabriel.economiza.exceptions.transacao.CofrinhoDestinoException;
import com.gabriel.economiza.models.enums.EnumTipoOperacao;
import com.gabriel.economiza.models.enums.EnumTipoTransacao;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class TransacaoCofrinho extends TransacaoBase {
    private Long idTransacaoCofrinho;
    private Cofrinho cofrinho;

    public TransacaoCofrinho(Long id, Usuario usuarioTransacao, LocalDateTime dataTransacao,
                             EnumTipoOperacao enumTipoOperacao,
                             BigDecimal valorTransacao, Cofrinho cofrinho, Long idTransacaoCofrinho)
    {
        super(id, usuarioTransacao, enumTipoOperacao, EnumTipoTransacao.COFRINHO, dataTransacao, valorTransacao);
        setIdTransacaoCofrinho(idTransacaoCofrinho);
        setCofrinho(cofrinho);
    }

    public void setIdTransacaoCofrinho(Long idTransacaoCofrinho) {
        this.idTransacaoCofrinho = idTransacaoCofrinho;
    }

    public void setCofrinho(Cofrinho cofrinho) {
        if (cofrinho == null) throw new CofrinhoDestinoException();
        this.cofrinho = cofrinho;
    }
}
