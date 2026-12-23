package com.estudo.livetest.domain.venda;

import com.estudo.livetest.repository.venda.VendaMongoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendaService {

    private final VendaMongoRepository repository;

    public VendaService(VendaMongoRepository repository) {
        this.repository = repository;
    }

    public List<Venda> listAll() {
        // TODO Etapa 2: findAll
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }

    public Venda getById(String id) {
        // TODO Etapa 2: orElseThrow com VendaNotFound
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }

    public Venda create(Venda venda) {
        // TODO Etapa 2: insert
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }

    // Quem chama já buscou a venda com getById; buscar de novo seria uma ida a mais ao banco.
    public Venda update(Venda venda) {
        // TODO Etapa 2: save
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }
}
