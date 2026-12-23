package com.estudo.livetest.api.venda;

import jakarta.validation.constraints.NotBlank;

public record CreateVendaRequest(
        @NotBlank
        String clienteId) {
}
