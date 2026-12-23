package com.estudo.livetest.repository.cliente;

import com.estudo.livetest.domain.cliente.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;

// Você escreve só a interface: o Spring Data cria a implementação em tempo de execução.
public interface ClienteMongoRepository extends MongoRepository<Cliente, String> {
}
