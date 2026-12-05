package com.gabriel.prototype.dtos.request;

import com.gabriel.prototype.models.enums.EnumTipoIndexador;
import com.gabriel.prototype.models.enums.EnumTipoOperacao;
import com.gabriel.prototype.models.enums.EnumTipoRendaFixa;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoInvestimentoRendaFixaRequestDTO(
        EnumTipoOperacao tipoOperacao,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        EnumTipoRendaFixa tipoRendaFixa,
        String nomeTitulo,
        EnumTipoIndexador indexador,
        BigDecimal taxa,
        LocalDateTime dataVencimento
) {
}
