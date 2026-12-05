package com.gabriel.prototype.dtos.response;

import com.gabriel.prototype.models.enums.EnumTipoInvestimento;
import com.gabriel.prototype.models.enums.EnumTipoOperacao;
import com.gabriel.prototype.models.enums.EnumTipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoInvestimentoCriptoResponseDTO(
        Long idTransacao,
        Long idTransacaoInvestimento,
        Long idInvestimentoCripto,
        Long idUsuario,
        EnumTipoTransacao tipoTransacao,
        EnumTipoOperacao tipoOperacao,
        EnumTipoInvestimento tipoInvestimento,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        String ticker,
        BigDecimal quantidade
) {
}
