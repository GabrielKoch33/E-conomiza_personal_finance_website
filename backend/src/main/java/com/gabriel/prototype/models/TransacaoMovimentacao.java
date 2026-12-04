package com.gabriel.prototype.models;

import com.gabriel.prototype.exceptions.transacao.CategoriaInvalidaException;
import com.gabriel.prototype.models.enums.EnumMeioDePagamento;
import com.gabriel.prototype.models.enums.EnumTipoOperacao;
import com.gabriel.prototype.models.enums.EnumTipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransacaoMovimentacao extends TransacaoBase {
    private Long idTransacaoMovimentacao;
    private final Categoria categoriaMovimentacao;
    private final EnumMeioDePagamento enumMeioDePagamento;
    private final String descricao;

    public TransacaoMovimentacao(Long id, Usuario usuarioTransacao, EnumTipoOperacao enumTipoOperacao,
                                 LocalDateTime dataTransacao, BigDecimal valorTransacao,
                                 Categoria categoriaMovimentacao, EnumMeioDePagamento enumMeioDePagamento, String descricao,
                                 Long idTransacaoMovimentacao)
    {
        super(id, usuarioTransacao, enumTipoOperacao, EnumTipoTransacao.MOVIMENTACAO, dataTransacao, valorTransacao);
        this.idTransacaoMovimentacao = idTransacaoMovimentacao;
        if (categoriaMovimentacao == null) throw new CategoriaInvalidaException();
        this.categoriaMovimentacao = categoriaMovimentacao;
        this.enumMeioDePagamento = enumMeioDePagamento;
        this.descricao = descricao.trim();
    }

    public Long getIdTransacaoMovimentacao() {
        return idTransacaoMovimentacao;
    }

    public Categoria getCategoriaMovimentacao() {
        return categoriaMovimentacao;
    }

    public EnumMeioDePagamento getEnumMeioDePagamento() {
        return enumMeioDePagamento;
    }

    public String getDescricao() {
        return descricao;
    }
}
