package com.gabriel.prototype.dtos.request;

import java.math.BigDecimal;

public record MetaRequestDTO(
        Long idCofrinho,
        BigDecimal valorAlvo
) {
}
