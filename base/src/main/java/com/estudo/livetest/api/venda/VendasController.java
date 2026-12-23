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

    // TODO Etapa 3: escreva GET /vendas, GET /vendas/{id} e POST /vendas (201 + Location)

    // TODO Etapa 5: escreva POST /vendas/{id}/item: monte AdicionarItemVendaMessage, chame
    //    producer.send e devolva ResponseEntity.accepted().build()
}
