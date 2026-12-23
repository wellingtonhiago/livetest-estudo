package com.estudo.livetest.api.produto;

import com.estudo.livetest.domain.produto.Produto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProdutoRequest(
        // TODO Etapa 4: @NotBlank
        String nome,
        String descricao,
        // TODO Etapa 4: @NotNull e @Positive (o @Positive sozinho aceita null!)
        BigDecimal valor) {

    public Produto toProduto(String id) {
        // TODO Etapa 3: new Produto(id, ...)
        throw new UnsupportedOperationException("Etapa 3: escreva este método");
    }
}
