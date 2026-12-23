package com.estudo.livetest.domain.venda;

import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;

public record ItemVenda(
        String produtoId,
        Integer quantidade,
        @Field(targetType = FieldType.DECIMAL128) BigDecimal valorTotal) {

    // Record é imutável: "alterar" significa devolver uma cópia nova.
    public ItemVenda somar(ItemVenda outro) {
        return new ItemVenda(
                produtoId,
                quantidade + outro.quantidade,
                valorTotal.add(outro.valorTotal));
    }
}
