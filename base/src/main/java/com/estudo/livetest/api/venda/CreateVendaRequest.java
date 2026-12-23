package com.estudo.livetest.api.venda;

import jakarta.validation.constraints.NotBlank;

public record CreateVendaRequest(
        // TODO Etapa 4: @NotBlank
        String clienteId) {
}
