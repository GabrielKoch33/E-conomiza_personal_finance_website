package com.gabriel.economiza.dtos.response;

import com.gabriel.economiza.models.enums.EnumTipoIndexador;
import com.gabriel.economiza.models.enums.EnumTipoInvestimento;
import com.gabriel.economiza.models.enums.EnumTipoOperacao;
import com.gabriel.economiza.models.enums.EnumTipoRendaFixa;
import com.gabriel.economiza.models.enums.EnumTipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoInvestimentoRendaFixaResponseDTO(
        Long idTransacao,
        Long idTransacaoInvestimento,
        Long idInvestimentoRendaFixa,
        Long idUsuario,
        EnumTipoTransacao tipoTransacao,
        EnumTipoOperacao tipoOperacao,
        EnumTipoInvestimento tipoInvestimento,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        EnumTipoRendaFixa tipoRendaFixa,
        String nomeTitulo,
        EnumTipoIndexador indexador,
        BigDecimal taxa,
        LocalDateTime dataVencimento
) {
}
