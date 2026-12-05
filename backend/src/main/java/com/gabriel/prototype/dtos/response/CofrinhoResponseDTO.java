package com.gabriel.prototype.dtos.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CofrinhoResponseDTO(
        Long id,
        Long idUsuarioCriador,
        String nome,
        LocalDateTime dataCriacao,
        boolean hasAutoDeposito,
        BigDecimal valorAutoDeposito
) {
}
