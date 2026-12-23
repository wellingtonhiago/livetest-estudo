package com.estudo.livetest.api.venda;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AdicionarItemVendaRequest(
        // TODO Etapa 4: @NotBlank
        String produtoId,
        // TODO Etapa 4: @NotNull e @Positive
        Integer quantidade) {
}
