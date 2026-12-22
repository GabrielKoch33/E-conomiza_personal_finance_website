package com.gabriel.economiza.models;

import com.gabriel.economiza.models.enums.EnumTipoInvestimento;
import com.gabriel.economiza.models.enums.EnumTipoOperacao;
import com.gabriel.economiza.models.enums.EnumTipoTransacao;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public abstract class TransacaoInvestimento extends TransacaoBase {
    private Long idTransacaoInvestimento;
    private EnumTipoInvestimento tipoInvestimento;

    protected TransacaoInvestimento(Long id, Usuario usuarioTransacao, EnumTipoOperacao enumTipoOperacao,
                                    LocalDateTime dataTransacao, BigDecimal valorTransacao,
                                    EnumTipoInvestimento enumTipoInvestimento, Long idTransacaoInvestimento)
    {
        super(id, usuarioTransacao, enumTipoOperacao, EnumTipoTransacao.INVESTIMENTO, dataTransacao, valorTransacao);
        setIdTransacaoInvestimento(idTransacaoInvestimento);
        setTipoInvestimento(enumTipoInvestimento);
    }

    public void setIdTransacaoInvestimento(Long idTransacaoInvestimento) {
        this.idTransacaoInvestimento = idTransacaoInvestimento;
    }

    public void setTipoInvestimento(EnumTipoInvestimento tipoInvestimento) {
        this.tipoInvestimento = tipoInvestimento;
    }
}
