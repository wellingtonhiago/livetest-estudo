package com.estudo.livetest.applicationservice.venda;

import com.estudo.livetest.domain.cliente.ClienteService;
import com.estudo.livetest.domain.venda.Venda;
import com.estudo.livetest.domain.venda.VendaService;
import org.springframework.stereotype.Service;

// Application service = caso de uso. Coordena mais de um domínio (cliente + venda).
@Service
public class CreateVendaApplicationService {

    private final VendaService vendaService;
    private final ClienteService clienteService;

    public CreateVendaApplicationService(VendaService vendaService, ClienteService clienteService) {
        this.vendaService = vendaService;
        this.clienteService = clienteService;
    }

    public Venda execute(String clienteId) {
        var cliente = clienteService.getById(clienteId);
        return vendaService.create(Venda.nova(cliente.id()));
    }
}
