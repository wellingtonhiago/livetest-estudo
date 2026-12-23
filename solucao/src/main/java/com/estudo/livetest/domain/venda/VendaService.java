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
        return repository.findAll();
    }

    public Venda getById(String id) {
        return repository.findById(id).orElseThrow(() -> new VendaNotFound(id));
    }

    public Venda create(Venda venda) {
        return repository.insert(venda);
    }

    // Quem chama já buscou a venda com getById; buscar de novo seria uma ida a mais ao banco.
    public Venda update(Venda venda) {
        return repository.save(venda);
    }
}
