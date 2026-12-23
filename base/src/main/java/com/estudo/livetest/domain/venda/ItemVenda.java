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
        // TODO Etapa 1: devolva um new ItemVenda com as quantidades somadas e os valores somados
        //    (BigDecimal usa .add)
        throw new UnsupportedOperationException("Etapa 1: escreva este método");
    }
}
