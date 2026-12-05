package com.gabriel.prototype.dtos.request;

import com.gabriel.prototype.models.enums.EnumMeioDePagamento;
import com.gabriel.prototype.models.enums.EnumTipoOperacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoMovimentacaoRequestDTO(
        EnumTipoOperacao tipoOperacao,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        Long idCategoria,
        EnumMeioDePagamento meioDePagamento,
        String descricao
) {
}
