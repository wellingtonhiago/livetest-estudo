package com.estudo.livetest.messaging.venda;

public record AdicionarItemVendaMessage(String vendaId, String produtoId, Integer quantidade) {
}
