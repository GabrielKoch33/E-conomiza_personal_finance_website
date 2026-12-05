package com.gabriel.prototype.dtos.response;

import com.gabriel.prototype.models.enums.EnumTipoOperacao;
import com.gabriel.prototype.models.enums.EnumTipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoResponseDTO(
        Long idTransacao,
        Long idUsuario,
        EnumTipoTransacao tipoTransacao,
        EnumTipoOperacao tipoOperacao,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao
) {
}
