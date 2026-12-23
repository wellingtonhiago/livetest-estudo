package com.estudo.livetest.domain.venda;

import com.estudo.livetest.domain.produto.Produto;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public record Venda(
        @Id String id,
        String clienteId,
        @Field(targetType = FieldType.DECIMAL128) BigDecimal valorTotal,
        List<ItemVenda> items,
        // TODO Etapa 7: anote este campo com @Version (org.springframework.data.annotation) para ligar
        //    o lock otimista
        Long version) {

    // Construtor compacto: roda sempre que uma Venda nasce.
    public Venda {
        // TODO Etapa 1: se items for null use List.of(); senão List.copyOf(items) para ninguém alterar
        //    por fora
    }

    public static Venda nova(String clienteId) {
        // TODO Etapa 1: id null (o Mongo gera), total BigDecimal.ZERO, lista vazia, version null
        throw new UnsupportedOperationException("Etapa 1: escreva este método");
    }

    // No original esta regra mora no application service. Aqui o domínio cuida dela.
    public Venda adicionarItem(Produto produto, int quantidade) {
        // TODO Etapa 1: 1) quantidade <= 0 lança IllegalArgumentException
        //    2) crie o ItemVenda novo (valor = produto.valor() x quantidade)
        //    3) copie items para um new ArrayList
        //    4) se já existe item do mesmo produto, troque por antigo.somar(novo); senão adicione
        //    5) devolva new Venda com o total recalculado
        throw new UnsupportedOperationException("Etapa 1: escreva este método");
    }

    private int posicaoDoProduto(String produtoId) {
        // TODO Etapa 1: percorra items com um for e devolva o índice; -1 se não achar
        throw new UnsupportedOperationException("Etapa 1: escreva este método");
    }

    private static BigDecimal somarTotal(List<ItemVenda> items) {
        // TODO Etapa 1: stream + map(ItemVenda::valorTotal) + reduce(BigDecimal.ZERO, BigDecimal::add)
        throw new UnsupportedOperationException("Etapa 1: escreva este método");
    }
}
