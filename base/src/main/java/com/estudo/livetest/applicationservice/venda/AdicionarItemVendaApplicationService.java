package com.estudo.livetest.applicationservice.venda;

import com.estudo.livetest.domain.produto.ProdutoService;
import com.estudo.livetest.domain.venda.Venda;
import com.estudo.livetest.domain.venda.VendaService;
import org.springframework.stereotype.Service;

@Service
public class AdicionarItemVendaApplicationService {

    private final VendaService vendaService;
    private final ProdutoService produtoService;

    public AdicionarItemVendaApplicationService(VendaService vendaService, ProdutoService produtoService) {
        this.vendaService = vendaService;
        this.produtoService = produtoService;
    }

    public Venda executar(String vendaId, String produtoId, int quantidade) {
        // TODO Etapa 2: busque venda e produto, chame venda.adicionarItem(...) e salve com
        //    vendaService.update
        throw new UnsupportedOperationException("Etapa 2: escreva este método");
    }
}
