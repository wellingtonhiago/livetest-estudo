package com.estudo.livetest;

import com.estudo.livetest.applicationservice.venda.AdicionarItemVendaApplicationService;
import com.estudo.livetest.applicationservice.venda.CreateVendaApplicationService;
import com.estudo.livetest.domain.cliente.Cliente;
import com.estudo.livetest.domain.cliente.ClienteNotFound;
import com.estudo.livetest.domain.cliente.ClienteService;
import com.estudo.livetest.domain.produto.Produto;
import com.estudo.livetest.domain.produto.ProdutoNotFound;
import com.estudo.livetest.domain.produto.ProdutoService;
import com.estudo.livetest.domain.venda.Venda;
import com.estudo.livetest.domain.venda.VendaNotFound;
import com.estudo.livetest.domain.venda.VendaService;
import com.estudo.livetest.repository.cliente.ClienteMongoRepository;
import com.estudo.livetest.repository.produto.ProdutoMongoRepository;
import com.estudo.livetest.repository.venda.VendaMongoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// Só a borda (repositório) é falsa. Os services são de verdade.
@Tag("etapa2")
class Etapa2ServicosTest {

    private final ClienteMongoRepository clientes = mock(ClienteMongoRepository.class);
    private final ProdutoMongoRepository produtos = mock(ProdutoMongoRepository.class);
    private final VendaMongoRepository vendas = mock(VendaMongoRepository.class);

    private final ClienteService clienteService = new ClienteService(clientes);
    private final ProdutoService produtoService = new ProdutoService(produtos);
    private final VendaService vendaService = new VendaService(vendas);

    private final Cliente ana = new Cliente("c1", "Ana", 34, null);
    private final Produto caneta = new Produto("p1", "Caneta", "Azul", new BigDecimal("2.50"));

    @Test
    @DisplayName("produto inexistente lança ProdutoNotFound, e não VendaNotFound como no original")
    void produtoInexistente() {
        when(produtos.findById("x")).thenReturn(Optional.empty());
        assertThrows(ProdutoNotFound.class, () -> produtoService.getById("x"));
    }

    @Test
    @DisplayName("update de cliente inexistente não grava nada")
    void updateInexistente() {
        when(clientes.findById("c1")).thenReturn(Optional.empty());
        assertThrows(ClienteNotFound.class, () -> clienteService.update(ana));
        verify(clientes, never()).save(any());
    }

    @Test
    @DisplayName("update de produto inexistente não grava nada")
    void updateProdutoInexistente() {
        when(produtos.existsById("p1")).thenReturn(false);
        assertThrows(ProdutoNotFound.class, () -> produtoService.update(caneta));
        verify(produtos, never()).save(any());
    }

    @Test
    @DisplayName("criar venda confere o cliente e insere uma venda vazia")
    void criarVenda() {
        when(clientes.findById("c1")).thenReturn(Optional.of(ana));
        when(vendas.insert(Venda.nova("c1"))).thenReturn(new Venda("v1", "c1", BigDecimal.ZERO, null, 0L));

        var venda = new CreateVendaApplicationService(vendaService, clienteService).execute("c1");

        assertEquals("v1", venda.id());
    }

    @Test
    @DisplayName("adicionar item grava a venda com o total recalculado")
    void adicionarItem() {
        var venda = new Venda("v1", "c1", BigDecimal.ZERO, null, 0L);
        when(vendas.findById("v1")).thenReturn(Optional.of(venda));
        when(produtos.findById("p1")).thenReturn(Optional.of(caneta));

        new AdicionarItemVendaApplicationService(vendaService, produtoService).executar("v1", "p1", 4);

        verify(vendas).save(venda.adicionarItem(caneta, 4));
    }

    @Test
    @DisplayName("adicionar item em venda inexistente lança VendaNotFound")
    void vendaInexistente() {
        when(vendas.findById("x")).thenReturn(Optional.empty());
        var service = new AdicionarItemVendaApplicationService(vendaService, produtoService);
        assertThrows(VendaNotFound.class, () -> service.executar("x", "p1", 1));
    }
}
