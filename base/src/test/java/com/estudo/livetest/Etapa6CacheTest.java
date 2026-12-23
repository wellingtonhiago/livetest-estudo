package com.estudo.livetest;

import com.estudo.livetest.config.CacheConfig;
import com.estudo.livetest.domain.produto.Produto;
import com.estudo.livetest.domain.produto.ProdutoService;
import com.estudo.livetest.repository.produto.ProdutoMongoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// Aqui o Spring precisa existir: @Cacheable só funciona através do proxy que ele cria.
// O cache é em memória, então não precisa de Redis ligado.
@Tag("etapa6")
@SpringJUnitConfig(Etapa6CacheTest.Config.class)
class Etapa6CacheTest {

    @Configuration
    @EnableCaching
    static class Config {
        @Bean
        ProdutoMongoRepository repository() {
            return mock(ProdutoMongoRepository.class);
        }

        @Bean
        ProdutoService service(ProdutoMongoRepository repository) {
            return new ProdutoService(repository);
        }

        @Bean
        CacheManager cacheManager() {
            return new ConcurrentMapCacheManager();
        }
    }

    @Autowired
    ProdutoMongoRepository repository;

    @Autowired
    ProdutoService service;

    @Autowired
    CacheManager cacheManager;

    private final Produto antigo = new Produto("p1", "Caneta", "Azul", new BigDecimal("2.50"));
    private final Produto novo = new Produto("p1", "Caneta", "Azul", new BigDecimal("3.00"));

    @BeforeEach
    void limpar() {
        reset(repository);
        cacheManager.getCache(ProdutoService.CACHE).clear();
    }

    @Test
    @DisplayName("segunda leitura vem do cache")
    void leUmaVez() {
        when(repository.findById("p1")).thenReturn(Optional.of(antigo));
        service.getById("p1");
        service.getById("p1");
        verify(repository, times(1)).findById("p1");
    }

    @Test
    @DisplayName("depois do update, a leitura traz o preço novo")
    void updateAtualizaCache() {
        when(repository.findById("p1")).thenReturn(Optional.of(antigo));
        when(repository.existsById("p1")).thenReturn(true);
        when(repository.save(novo)).thenReturn(novo);
        service.getById("p1");
        service.update(novo);
        assertEquals(novo, service.getById("p1"));
    }

    @Test
    @DisplayName("CacheConfig está ligado com @EnableCaching")
    void anotada() {
        assertTrue(CacheConfig.class.isAnnotationPresent(EnableCaching.class));
    }
}
