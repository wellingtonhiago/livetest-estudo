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
        return repository.findAll();
    }

    public Cliente getById(String id) {
        return repository.findById(id).orElseThrow(() -> new ClienteNotFound(id));
    }

    public Cliente create(Cliente cliente) {
        return repository.insert(cliente);
    }

    public Cliente update(Cliente cliente) {
        getById(cliente.id());
        return repository.save(cliente);
    }
}
