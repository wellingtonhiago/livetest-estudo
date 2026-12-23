package com.estudo.livetest.domain.produto;

import com.estudo.livetest.repository.produto.ProdutoMongoRepository;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    public static final String CACHE = "produtos";

    private final ProdutoMongoRepository repository;

    public ProdutoService(ProdutoMongoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> listAll() {
        // TODO Etapa 2: igual ao ClienteService
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }

    // TODO Etapa 6: anote com @Cacheable(cacheNames = CACHE, key = "#id")
    public Produto getById(String id) {
        // TODO Etapa 2: lance ProdutoNotFound. (No original aqui está VendaNotFound: é um bug!)
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }

    public Produto create(Produto produto) {
        // TODO Etapa 2: insert
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }

    // TODO Etapa 6: anote com @CachePut(cacheNames = CACHE, key = "#produto.id()") para o cache não
    //    ficar velho
    public Produto update(Produto produto) {
        // TODO Etapa 2: verifique se existe (existsById) e lance ProdutoNotFound; depois save
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }
}
