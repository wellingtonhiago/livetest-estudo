package com.estudo.livetest.api.venda;

import com.estudo.livetest.domain.venda.Venda;

import java.math.BigDecimal;
import java.util.List;

public record VendaDTO(String id, String clienteId, BigDecimal valorTotal, List<ItemVendaDTO> items) {

    public static VendaDTO from(Venda venda) {
        // TODO Etapa 3: converta também a lista:
        //    venda.items().stream().map(ItemVendaDTO::from).toList()
        throw new UnsupportedOperationException("Etapa 3: escreva este método");
    }
}
