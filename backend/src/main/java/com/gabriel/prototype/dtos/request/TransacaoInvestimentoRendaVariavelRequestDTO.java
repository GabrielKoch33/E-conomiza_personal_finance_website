package com.gabriel.prototype.dtos.request;

import com.gabriel.prototype.models.enums.EnumTipoOperacao;
import com.gabriel.prototype.models.enums.EnumTipoRendaVariavel;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoInvestimentoRendaVariavelRequestDTO(
        EnumTipoOperacao tipoOperacao,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        EnumTipoRendaVariavel tipoRendaVariavel,
        String ticker,
        int quantidadeComprada
) {
}
