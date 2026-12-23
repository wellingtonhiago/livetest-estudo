package com.estudo.livetest;

import com.estudo.livetest.api.produto.ProdutosController;
import com.estudo.livetest.api.venda.VendasController;
import com.estudo.livetest.applicationservice.venda.CreateVendaApplicationService;
import com.estudo.livetest.domain.cliente.Cliente;
import com.estudo.livetest.domain.cliente.ClienteService;
import com.estudo.livetest.domain.produto.Produto;
import com.estudo.livetest.domain.produto.ProdutoService;
import com.estudo.livetest.domain.venda.Venda;
import com.estudo.livetest.domain.venda.VendaService;
import com.estudo.livetest.repository.cliente.ClienteMongoRepository;
import com.estudo.livetest.repository.produto.ProdutoMongoRepository;
import com.estudo.livetest.repository.venda.VendaMongoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// MockMvc simula HTTP sem abrir porta. standaloneSetup sobe só o controller.
@Tag("etapa3")
class Etapa3ApiTest {

    private final ClienteMongoRepository clientes = mock(ClienteMongoRepository.class);
    private final ProdutoMongoRepository produtos = mock(ProdutoMongoRepository.class);
    private final VendaMongoRepository vendas = mock(VendaMongoRepository.class);

    private final VendaService vendaService = new VendaService(vendas);
    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(
            new ProdutosController(new ProdutoService(produtos)),
            new VendasController(vendaService,
                    new CreateVendaApplicationService(vendaService, new ClienteService(clientes)), null))
            .build();

    private final Produto caneta = new Produto("p1", "Caneta", "Azul", new BigDecimal("2.50"));

    @Test
    @DisplayName("GET /produtos responde 200 (o original responde 202)")
    void listar() throws Exception {
        when(produtos.findAll()).thenReturn(List.of(caneta));
        mvc.perform(get("/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Caneta"));
    }

    @Test
    @DisplayName("POST /produtos responde 201 com Location")
    void criarProduto() throws Exception {
        when(produtos.insert(any(Produto.class))).thenReturn(caneta);
        mvc.perform(post("/produtos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Caneta\",\"descricao\":\"Azul\",\"valor\":2.50}"))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/produtos/p1"))
                .andExpect(jsonPath("$.id").value("p1"));
    }

    @Test
    @DisplayName("POST /vendas responde 201 e devolve a venda vazia")
    void criarVenda() throws Exception {
        when(clientes.findById("c1")).thenReturn(Optional.of(new Cliente("c1", "Ana", 34, null)));
        when(vendas.insert(any(Venda.class))).thenReturn(new Venda("v1", "c1", BigDecimal.ZERO, null, 0L));
        mvc.perform(post("/vendas").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":\"c1\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.items.length()").value(0));
    }
}
