package com.gabriel.economiza.models;

import com.gabriel.economiza.exceptions.transacao.CategoriaInvalidaException;
import com.gabriel.economiza.models.enums.EnumMeioDePagamento;
import com.gabriel.economiza.models.enums.EnumTipoOperacao;
import com.gabriel.economiza.models.enums.EnumTipoTransacao;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class TransacaoMovimentacao extends TransacaoBase {
    private Long idTransacaoMovimentacao;
    private Categoria categoriaMovimentacao;
    private EnumMeioDePagamento enumMeioDePagamento;
    private String descricao;

    public TransacaoMovimentacao(Long id, Usuario usuarioTransacao, EnumTipoOperacao enumTipoOperacao,
                                 LocalDateTime dataTransacao, BigDecimal valorTransacao,
                                 Categoria categoriaMovimentacao, EnumMeioDePagamento enumMeioDePagamento, String descricao,
                                 Long idTransacaoMovimentacao)
    {
        super(id, usuarioTransacao, enumTipoOperacao, EnumTipoTransacao.MOVIMENTACAO, dataTransacao, valorTransacao);
        setIdTransacaoMovimentacao(idTransacaoMovimentacao);
        setCategoriaMovimentacao(categoriaMovimentacao);
        setEnumMeioDePagamento(enumMeioDePagamento);
        setDescricao(descricao);
    }

    public void setIdTransacaoMovimentacao(Long idTransacaoMovimentacao) {
        this.idTransacaoMovimentacao = idTransacaoMovimentacao;
    }

    public void setCategoriaMovimentacao(Categoria categoriaMovimentacao) {
        if (categoriaMovimentacao == null) throw new CategoriaInvalidaException();
        this.categoriaMovimentacao = categoriaMovimentacao;
    }

    public void setEnumMeioDePagamento(EnumMeioDePagamento enumMeioDePagamento) {
        this.enumMeioDePagamento = enumMeioDePagamento;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
