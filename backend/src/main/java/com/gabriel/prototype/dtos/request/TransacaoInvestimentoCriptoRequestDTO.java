package com.gabriel.prototype.dtos.request;

import com.gabriel.prototype.models.enums.EnumTipoOperacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoInvestimentoCriptoRequestDTO(
        EnumTipoOperacao tipoOperacao,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        String ticker,
        BigDecimal quantidade
) {
}
