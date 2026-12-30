package com.gabriel.economiza.dtos.request;

import com.gabriel.economiza.models.enums.EnumTipoOperacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoCofrinhoRequestDTO(
        EnumTipoOperacao tipoOperacao,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        Long idCofrinho
) {
}
