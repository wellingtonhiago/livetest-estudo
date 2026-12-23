package com.estudo.livetest.api.venda;

import com.estudo.livetest.domain.venda.ItemVenda;

import java.math.BigDecimal;

public record ItemVendaDTO(String produtoId, Integer quantidade, BigDecimal valorTotal) {

    public static ItemVendaDTO from(ItemVenda item) {
        return new ItemVendaDTO(item.produtoId(), item.quantidade(), item.valorTotal());
    }
}
