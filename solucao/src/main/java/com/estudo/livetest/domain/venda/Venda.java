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
        @Version
        Long version) {

    // Construtor compacto: roda sempre que uma Venda nasce.
    public Venda {
        items = items == null ? List.of() : List.copyOf(items);
    }

    public static Venda nova(String clienteId) {
        return new Venda(null, clienteId, BigDecimal.ZERO, List.of(), null);
    }

    // No original esta regra mora no application service. Aqui o domínio cuida dela.
    public Venda adicionarItem(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("quantidade deve ser maior que zero");
        }

        var novoItem = new ItemVenda(
                produto.id(),
                quantidade,
                produto.valor().multiply(BigDecimal.valueOf(quantidade)));

        var novosItems = new ArrayList<>(items);
        var posicao = posicaoDoProduto(produto.id());

        if (posicao >= 0) {
            novosItems.set(posicao, novosItems.get(posicao).somar(novoItem));
        } else {
            novosItems.add(novoItem);
        }

        return new Venda(id, clienteId, somarTotal(novosItems), novosItems, version);
    }

    private int posicaoDoProduto(String produtoId) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).produtoId().equals(produtoId)) {
                return i;
            }
        }
        return -1;
    }

    private static BigDecimal somarTotal(List<ItemVenda> items) {
        return items.stream()
                .map(ItemVenda::valorTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
