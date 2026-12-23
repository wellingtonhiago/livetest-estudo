package com.estudo.livetest;

import com.estudo.livetest.api.exception.GlobalExceptionHandler;
import com.estudo.livetest.api.produto.ProdutosController;
import com.estudo.livetest.domain.produto.ProdutoService;
import com.estudo.livetest.repository.produto.ProdutoMongoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Tag("etapa4")
class Etapa4ErrosTest {

    private final ProdutoMongoRepository produtos = mock(ProdutoMongoRepository.class);
    private final MockMvc mvc = MockMvcBuilders
            .standaloneSetup(new ProdutosController(new ProdutoService(produtos)))
            .setControllerAdvice(new GlobalExceptionHandler())
            .build();

    @Test
    @DisplayName("a classe está ligada com @RestControllerAdvice")
    void anotada() {
        assertTrue(GlobalExceptionHandler.class.isAnnotationPresent(RestControllerAdvice.class));
    }

    @Test
    @DisplayName("produto inexistente vira 404 com mensagem clara")
    void naoEncontrado() throws Exception {
        when(produtos.findById("x")).thenReturn(Optional.empty());
        mvc.perform(get("/produtos/x"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("produto não encontrado - x"));
    }

    @Test
    @DisplayName("valor negativo vira 400 e nada é gravado")
    void invalido() throws Exception {
        mvc.perform(post("/produtos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"\",\"valor\":-1}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erros.length()").value(2));
        verify(produtos, never()).insert(any(com.estudo.livetest.domain.produto.Produto.class));
    }
}
