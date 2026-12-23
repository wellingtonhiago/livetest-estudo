package com.estudo.livetest.api.produto;

import com.estudo.livetest.domain.produto.Produto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProdutoRequest(
        @NotBlank
        String nome,
        String descricao,
        @NotNull @Positive
        BigDecimal valor) {

    public Produto toProduto(String id) {
        return new Produto(id, nome, descricao, valor);
    }
}
