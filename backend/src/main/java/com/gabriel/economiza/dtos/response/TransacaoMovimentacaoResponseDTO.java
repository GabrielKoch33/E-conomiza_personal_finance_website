package com.gabriel.economiza.dtos.response;

import com.gabriel.economiza.models.enums.EnumMeioDePagamento;
import com.gabriel.economiza.models.enums.EnumTipoOperacao;
import com.gabriel.economiza.models.enums.EnumTipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoMovimentacaoResponseDTO(
        Long idTransacao,
        Long idTransacaoMovimentacao,
        Long idUsuario,
        EnumTipoTransacao tipoTransacao,
        EnumTipoOperacao tipoOperacao,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        Long idCategoria,
        EnumMeioDePagamento meioDePagamento,
        String descricao
) {
}
