package com.gabriel.economiza.dtos.response;

import com.gabriel.economiza.models.enums.EnumTipoInvestimento;
import com.gabriel.economiza.models.enums.EnumTipoOperacao;
import com.gabriel.economiza.models.enums.EnumTipoTransacao;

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
