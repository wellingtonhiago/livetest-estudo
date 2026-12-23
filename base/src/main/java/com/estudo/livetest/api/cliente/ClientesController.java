package com.estudo.livetest.api.cliente;

import com.estudo.livetest.domain.cliente.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

// Exemplo pronto. Leia com calma: você vai repetir o padrão em ProdutosController e VendasController.
@RestController
@RequestMapping("/clientes")
public class ClientesController {

    private final ClienteService service;

    public ClientesController(ClienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<ClienteDTO> listAll() {
        return ClienteDTO.from(service.listAll());          // 200 OK
    }

    @GetMapping("/{id}")
    public ClienteDTO get(@PathVariable String id) {
        return ClienteDTO.from(service.getById(id));        // 200, ou 404 pelo handler global
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> create(@Valid @RequestBody ClienteRequest request) {
        var cliente = service.create(request.toCliente(null));
        var uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(cliente.id()).toUri();
        return ResponseEntity.created(uri).body(ClienteDTO.from(cliente));   // 201 + Location
    }

    @PutMapping("/{id}")
    public ClienteDTO update(@PathVariable String id, @Valid @RequestBody ClienteRequest request) {
        return ClienteDTO.from(service.update(request.toCliente(id)));
    }
}
