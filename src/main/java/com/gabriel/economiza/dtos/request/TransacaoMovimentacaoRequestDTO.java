package com.gabriel.economiza.dtos.request;

import com.gabriel.economiza.models.enums.EnumMeioDePagamento;
import com.gabriel.economiza.models.enums.EnumTipoOperacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoMovimentacaoRequestDTO(
        BigDecimal valorTransacao,
        String descricao,
        LocalDateTime dataTransacao,
        Long idCategoria,
        EnumTipoOperacao tipoOperacao,
        EnumMeioDePagamento meioDePagamento
) {
}
