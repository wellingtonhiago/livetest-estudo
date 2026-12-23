package com.estudo.livetest.api.produto;

import com.estudo.livetest.domain.produto.Produto;

import java.math.BigDecimal;
import java.util.List;

public record ProdutoDTO(String id, String nome, String descricao, BigDecimal valor) {

    public static ProdutoDTO from(Produto produto) {
        // TODO Etapa 3: copie os 4 campos
        throw new UnsupportedOperationException("Etapa 3: escreva este método");
    }

    public static List<ProdutoDTO> from(List<Produto> produtos) {
        // TODO Etapa 3: stream + map + toList
        throw new UnsupportedOperationException("Etapa 3: escreva este método");
    }
}
