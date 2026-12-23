package com.estudo.livetest.domain.produto;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;

// Dinheiro = BigDecimal (o original usa Double). DECIMAL128 guarda como número exato no Mongo.
public record Produto(
        @Id String id,
        String nome,
        String descricao,
        @Field(targetType = FieldType.DECIMAL128) BigDecimal valor) {
}
