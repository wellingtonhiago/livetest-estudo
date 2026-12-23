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
        // TODO Etapa 2: busque o cliente (lança 404 se não existir), crie Venda.nova(...) e salve com
        //    vendaService.create
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }
}
