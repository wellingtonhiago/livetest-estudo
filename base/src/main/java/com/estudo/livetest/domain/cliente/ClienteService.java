package com.estudo.livetest.domain.cliente;

import com.estudo.livetest.repository.cliente.ClienteMongoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteMongoRepository repository;

    // Injeção por construtor: campo final, dependência explícita, fácil de testar.
    public ClienteService(ClienteMongoRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> listAll() {
        // TODO Etapa 2: devolva repository.findAll()
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }

    public Cliente getById(String id) {
        // TODO Etapa 2: findById devolve Optional. Use orElseThrow com uma lambda que cria
        //    ClienteNotFound
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }

    public Cliente create(Cliente cliente) {
        // TODO Etapa 2: insert (só cria) em vez de save (cria ou substitui)
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }

    public Cliente update(Cliente cliente) {
        // TODO Etapa 2: reaproveite getById para lançar 404 se não existir; depois save
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }
}
