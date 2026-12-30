package com.gabriel.economiza.dtos.request;

import com.gabriel.economiza.models.enums.EnumTipoIndexador;
import com.gabriel.economiza.models.enums.EnumTipoOperacao;
import com.gabriel.economiza.models.enums.EnumTipoRendaFixa;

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
