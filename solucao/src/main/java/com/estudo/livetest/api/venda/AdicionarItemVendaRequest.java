package com.estudo.livetest.api.venda;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AdicionarItemVendaRequest(
        @NotBlank
        String produtoId,
        @NotNull @Positive
        Integer quantidade) {
}
