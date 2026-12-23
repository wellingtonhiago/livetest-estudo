package com.estudo.livetest.migration.mongo;

import com.estudo.livetest.domain.cliente.Cliente;
import com.estudo.livetest.domain.cliente.Endereco;
import com.estudo.livetest.repository.cliente.ClienteMongoRepository;
import io.mongock.api.annotations.ChangeUnit;
import io.mongock.api.annotations.Execution;
import io.mongock.api.annotations.RollbackExecution;

// Roda UMA vez. O Mongock anota no banco que o id "0001" já foi executado.
@ChangeUnit(id = "0001", order = "1", author = "estudo")
public class V0001CargaClientes {

    @Execution
    public void executar(ClienteMongoRepository repository) {
        repository.insert(new Cliente(null, "Ana Lima", 34, new Endereco("Rua das Flores", "10", "casa")));
        repository.insert(new Cliente(null, "Bruno Reis", 51, new Endereco("Av. Central", "250", "apto 32")));
    }

    @RollbackExecution
    public void desfazer(ClienteMongoRepository repository) {
        repository.deleteAll();
    }
}
