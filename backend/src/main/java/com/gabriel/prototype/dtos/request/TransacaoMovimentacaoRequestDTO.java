package com.gabriel.prototype.dtos.request;

import com.gabriel.prototype.models.enums.EnumMeioDePagamento;
import com.gabriel.prototype.models.enums.EnumTipoOperacao;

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
