package com.estudo.livetest.api.venda;

import com.estudo.livetest.domain.venda.Venda;

import java.math.BigDecimal;
import java.util.List;

public record VendaDTO(String id, String clienteId, BigDecimal valorTotal, List<ItemVendaDTO> items) {

    public static VendaDTO from(Venda venda) {
        return new VendaDTO(
                venda.id(),
                venda.clienteId(),
                venda.valorTotal(),
                venda.items().stream().map(ItemVendaDTO::from).toList());
    }
}
