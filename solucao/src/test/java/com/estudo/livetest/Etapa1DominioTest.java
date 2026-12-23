package com.estudo.livetest;

import com.estudo.livetest.domain.produto.Produto;
import com.estudo.livetest.domain.venda.ItemVenda;
import com.estudo.livetest.domain.venda.Venda;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Java puro: sem Spring, sem banco. Por isso roda em milissegundos.
@Tag("etapa1")
class Etapa1DominioTest {

    private final Produto caneta = new Produto("p1", "Caneta", "Azul", new BigDecimal("2.50"));
    private final Produto caderno = new Produto("p2", "Caderno", "96 folhas", new BigDecimal("18.90"));

    @Test
    @DisplayName("venda nova começa vazia e com total zero")
    void vendaNova() {
        var venda = Venda.nova("c1");
        assertEquals("c1", venda.clienteId());
        assertEquals(BigDecimal.ZERO, venda.valorTotal());
        assertEquals(0, venda.items().size());
    }

    @Test
    @DisplayName("produtos diferentes viram itens diferentes e o total soma tudo")
    void produtosDiferentes() {
        var venda = Venda.nova("c1").adicionarItem(caneta, 2).adicionarItem(caderno, 1);
        assertEquals(2, venda.items().size());
        assertEquals(new BigDecimal("23.90"), venda.valorTotal());
    }

    @Test
    @DisplayName("mesmo produto soma na mesma linha")
    void mesmoProduto() {
        var venda = Venda.nova("c1").adicionarItem(caneta, 2).adicionarItem(caneta, 3);
        assertEquals(1, venda.items().size());
        assertEquals(new ItemVenda("p1", 5, new BigDecimal("12.50")), venda.items().get(0));
        assertEquals(new BigDecimal("12.50"), venda.valorTotal());
    }

    @Test
    @DisplayName("adicionar item não altera a venda original (imutabilidade)")
    void imutavel() {
        var antes = Venda.nova("c1");
        antes.adicionarItem(caneta, 1);
        assertEquals(0, antes.items().size());
    }

    @Test
    @DisplayName("mexer na lista de fora não mexe na venda")
    void copiaDefensiva() {
        var lista = new ArrayList<ItemVenda>();
        var venda = new Venda("v1", "c1", BigDecimal.ZERO, lista, null);
        lista.add(new ItemVenda("p1", 1, BigDecimal.ONE));
        assertEquals(0, venda.items().size());
    }

    @Test
    @DisplayName("quantidade zero ou negativa é recusada")
    void quantidadeInvalida() {
        var venda = Venda.nova("c1");
        assertThrows(IllegalArgumentException.class, () -> venda.adicionarItem(caneta, 0));
        assertThrows(IllegalArgumentException.class, () -> venda.adicionarItem(caneta, -1));
    }

    @Test
    @DisplayName("0.10 x 3 dá exatamente 0.30 (com double daria 0.30000000000000004)")
    void dinheiroExato() {
        var bala = new Produto("p3", "Bala", "", new BigDecimal("0.10"));
        assertEquals(new BigDecimal("0.30"), Venda.nova("c1").adicionarItem(bala, 3).valorTotal());
    }
}
