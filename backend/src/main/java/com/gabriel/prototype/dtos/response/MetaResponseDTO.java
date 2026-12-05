package com.gabriel.prototype.dtos.response;

import java.math.BigDecimal;

public record MetaResponseDTO(
        Long id,
        Long idCofrinho,
        BigDecimal valorAlvo
) {
}
