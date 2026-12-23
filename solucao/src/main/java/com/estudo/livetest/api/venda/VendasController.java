package com.estudo.livetest.api.venda;

import com.estudo.livetest.applicationservice.venda.CreateVendaApplicationService;
import com.estudo.livetest.domain.venda.VendaService;
import com.estudo.livetest.messaging.venda.AdicionarItemVendaMessage;
import com.estudo.livetest.messaging.venda.AdicionarItemVendaProducer;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/vendas")
public class VendasController {

    private final VendaService vendaService;
    private final CreateVendaApplicationService createVenda;
    private final AdicionarItemVendaProducer producer;

    public VendasController(VendaService vendaService,
                            CreateVendaApplicationService createVenda,
                            AdicionarItemVendaProducer producer) {
        this.vendaService = vendaService;
        this.createVenda = createVenda;
        this.producer = producer;
    }

    @GetMapping
    public List<VendaDTO> listAll() {
        return vendaService.listAll().stream().map(VendaDTO::from).toList();
    }

    @GetMapping("/{id}")
    public VendaDTO get(@PathVariable String id) {
        return VendaDTO.from(vendaService.getById(id));
    }

    @PostMapping
    public ResponseEntity<VendaDTO> create(@Valid @RequestBody CreateVendaRequest request) {
        var venda = createVenda.execute(request.clienteId());
        var uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(venda.id()).toUri();
        return ResponseEntity.created(uri).body(VendaDTO.from(venda));
    }

    // Aqui o 202 está certo: o pedido foi aceito, mas o item ainda não foi gravado.
    @PostMapping("/{id}/item")
    public ResponseEntity<Void> addItem(@PathVariable String id,
                                        @Valid @RequestBody AdicionarItemVendaRequest request) {
        producer.send(new AdicionarItemVendaMessage(id, request.produtoId(), request.quantidade()));
        return ResponseEntity.accepted().build();
    }
}
