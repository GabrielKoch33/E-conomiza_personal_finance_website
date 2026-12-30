package com.gabriel.economiza.models;

import com.gabriel.economiza.exceptions.transacao.QuantidadeCompradaException;
import com.gabriel.economiza.exceptions.transacao.TickerInvalidoException;
import com.gabriel.economiza.models.enums.EnumTipoInvestimento;
import com.gabriel.economiza.models.enums.EnumTipoOperacao;
import com.gabriel.economiza.models.enums.EnumTipoRendaVariavel;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class TransacaoInvestimentoRendaVariavel extends TransacaoInvestimento {
    private Long idInvestimentoRendaVariavel;
    private EnumTipoRendaVariavel enumTipoRendaVariavel;
    private String ticker;
    private int quantidadeComprada;

    public TransacaoInvestimentoRendaVariavel(Long id, Usuario usuarioTransacao, EnumTipoOperacao enumTipoOperacao,
                                              LocalDateTime dataTransacao, BigDecimal valorTransacao,
                                              EnumTipoRendaVariavel enumTipoRendaVariavel,
                                              String ticker, int quantidadeComprada,
                                              Long idTransacaoInvestimento, Long idInvestimentoRendaVariavel
                                              )
    {
        super(id, usuarioTransacao, enumTipoOperacao, dataTransacao, valorTransacao, EnumTipoInvestimento.RENDA_VARIAVEL, idTransacaoInvestimento);
        setIdInvestimentoRendaVariavel(idInvestimentoRendaVariavel);
        setEnumTipoRendaVariavel(enumTipoRendaVariavel);
        setTicker(ticker);
        setQuantidadeComprada(quantidadeComprada);
    }

    public void setIdInvestimentoRendaVariavel(Long idInvestimentoRendaVariavel) {
        this.idInvestimentoRendaVariavel = idInvestimentoRendaVariavel;
    }

    public void setEnumTipoRendaVariavel(EnumTipoRendaVariavel enumTipoRendaVariavel) {
        this.enumTipoRendaVariavel = enumTipoRendaVariavel;
    }

    public void setTicker(String ticker) {
        if (ticker == null || ticker.isBlank() || ticker.length() > 20) throw new TickerInvalidoException();
        this.ticker = ticker;
    }

    public void setQuantidadeComprada(int quantidadeComprada) {
        if (quantidadeComprada <= 0) throw new QuantidadeCompradaException();
        this.quantidadeComprada = quantidadeComprada;
    }
}
