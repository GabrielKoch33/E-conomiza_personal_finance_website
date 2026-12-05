package com.gabriel.prototype.dtos.request;

import java.math.BigDecimal;

public record CofrinhoRequestDTO(
        String nome,
        boolean hasAutoDeposito,
        BigDecimal valorAutoDeposito
) {
}
