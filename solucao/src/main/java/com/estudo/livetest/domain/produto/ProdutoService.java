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
        return repository.findAll();
    }

    @Cacheable(cacheNames = CACHE, key = "#id")
    public Produto getById(String id) {
        return repository.findById(id).orElseThrow(() -> new ProdutoNotFound(id));
    }

    public Produto create(Produto produto) {
        return repository.insert(produto);
    }

    @CachePut(cacheNames = CACHE, key = "#produto.id()")
    public Produto update(Produto produto) {
        if (!repository.existsById(produto.id())) {
            throw new ProdutoNotFound(produto.id());
        }
        return repository.save(produto);
    }
}
