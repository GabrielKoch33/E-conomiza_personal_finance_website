package com.gabriel.prototype.models;

import com.gabriel.prototype.exceptions.transacao.DataTransacaoException;
import com.gabriel.prototype.exceptions.transacao.TransacaoException;
import com.gabriel.prototype.exceptions.transacao.UsuarioCriadorException;
import com.gabriel.prototype.exceptions.transacao.ValorTransacaoException;
import com.gabriel.prototype.models.enums.EnumTipoOperacao;
import com.gabriel.prototype.models.enums.EnumTipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class TransacaoBase {
    private Long id;
    private Usuario usuarioTransacao;
    private EnumTipoOperacao enumTipoOperacao;
    private EnumTipoTransacao enumTipoTransacao;
    private LocalDateTime dataTransacao;
    private BigDecimal valorTransacao;

    protected TransacaoBase(Long id, Usuario usuarioTransacao,
                            EnumTipoOperacao enumTipoOperacao, EnumTipoTransacao enumTipoTransacao,
                            LocalDateTime dataTransacao, BigDecimal valorTransacao) throws TransacaoException
    {
        setId(id);
        setEnumTipoOperacao(enumTipoOperacao);
        setEnumTipoTransacao(enumTipoTransacao);
        setUsuarioTransacao(usuarioTransacao);
        setDataTransacao(dataTransacao);
        setValorTransacao(valorTransacao);
    }

    public Long getId() {
        return id;
    }

    public Usuario getUsuarioTransacao() {
        return usuarioTransacao;
    }

    public EnumTipoOperacao getTipoOperacao() {
        return enumTipoOperacao;
    }

    public EnumTipoTransacao getTipoTransacao() {
        return enumTipoTransacao;
    }

    public LocalDateTime getDataTransacao() {
        return dataTransacao;
    }

    public BigDecimal getValorTransacao() {
        return valorTransacao;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsuarioTransacao(Usuario usuarioTransacao) {
        if (usuarioTransacao == null) throw new UsuarioCriadorException();
        this.usuarioTransacao = usuarioTransacao;
    }

    public void setEnumTipoOperacao(EnumTipoOperacao enumTipoOperacao) {
        this.enumTipoOperacao = enumTipoOperacao;
    }

    public void setEnumTipoTransacao(EnumTipoTransacao enumTipoTransacao) {
        this.enumTipoTransacao = enumTipoTransacao;
    }

    public void setDataTransacao(LocalDateTime dataTransacao) {
        if (dataTransacao == null || dataTransacao.isAfter(LocalDateTime.now())) throw new DataTransacaoException();
        this.dataTransacao = dataTransacao;
    }

    public void setValorTransacao(BigDecimal valorTransacao) {
        if (valorTransacao == null || valorTransacao.compareTo(BigDecimal.ZERO) <= 0) throw new ValorTransacaoException();
        this.valorTransacao = valorTransacao;
    }
}
