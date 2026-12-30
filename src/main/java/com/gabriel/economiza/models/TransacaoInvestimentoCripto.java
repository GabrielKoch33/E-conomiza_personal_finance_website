package com.gabriel.economiza.models;

import com.gabriel.economiza.exceptions.transacao.QuantidadeCompradaException;
import com.gabriel.economiza.exceptions.transacao.TickerInvalidoException;
import com.gabriel.economiza.models.enums.EnumTipoInvestimento;
import com.gabriel.economiza.models.enums.EnumTipoOperacao;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class TransacaoInvestimentoCripto extends TransacaoInvestimento {
    private Long idInvestimentoCripto;
    private String ticker;
    private BigDecimal quantidade;

    public TransacaoInvestimentoCripto(Long id, Usuario usuarioTransacao,
                                       EnumTipoOperacao tipoOperacao, LocalDateTime dataTransacao,
                                       BigDecimal valorTransacao, String ticker,
                                       BigDecimal quantidade, Long idTransacaoInvestimento, Long idInvestimentoCripto)
    {
        super(id, usuarioTransacao, tipoOperacao, dataTransacao, valorTransacao, EnumTipoInvestimento.CRIPTO, idTransacaoInvestimento);
        setIdInvestimentoCripto(idInvestimentoCripto);
        setTicker(ticker);
        setQuantidade(quantidade);
    }

    public void setIdInvestimentoCripto(Long idInvestimentoCripto) {
        this.idInvestimentoCripto = idInvestimentoCripto;
    }

    public void setTicker(String ticker) {
        if (ticker == null || ticker.isBlank() || ticker.length() > 10) throw new TickerInvalidoException();
        this.ticker = ticker;
    }

    public void setQuantidade(BigDecimal quantidade) {
        if (quantidade == null || quantidade.compareTo(BigDecimal.ZERO) <= 0) throw new QuantidadeCompradaException();
        this.quantidade = quantidade;
    }
}
