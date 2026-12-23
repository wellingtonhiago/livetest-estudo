package com.estudo.livetest.repository.venda;

import com.estudo.livetest.domain.venda.Venda;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface VendaMongoRepository extends MongoRepository<Venda, String> {
}
