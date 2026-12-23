package com.estudo.livetest.repository.produto;

import com.estudo.livetest.domain.produto.Produto;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProdutoMongoRepository extends MongoRepository<Produto, String> {
}
