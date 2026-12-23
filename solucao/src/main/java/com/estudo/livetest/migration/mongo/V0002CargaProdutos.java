package com.estudo.livetest.migration.mongo;

import com.estudo.livetest.domain.produto.Produto;
import com.estudo.livetest.repository.produto.ProdutoMongoRepository;
import io.mongock.api.annotations.ChangeUnit;
import io.mongock.api.annotations.Execution;
import io.mongock.api.annotations.RollbackExecution;

import java.math.BigDecimal;

@ChangeUnit(id = "0002", order = "2", author = "estudo")
public class V0002CargaProdutos {

    @Execution
    public void executar(ProdutoMongoRepository repository) {
        repository.insert(new Produto(null, "Caneta", "Azul", new BigDecimal("2.50")));
        repository.insert(new Produto(null, "Caderno", "96 folhas", new BigDecimal("18.90")));
        repository.insert(new Produto(null, "Mochila", "20 litros", new BigDecimal("149.00")));
    }

    @RollbackExecution
    public void desfazer(ProdutoMongoRepository repository) {
        repository.deleteAll();
    }
}
