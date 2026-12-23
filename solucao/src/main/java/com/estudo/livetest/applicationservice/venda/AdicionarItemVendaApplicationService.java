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
        var venda = vendaService.getById(vendaId);
        var produto = produtoService.getById(produtoId);
        return vendaService.update(venda.adicionarItem(produto, quantidade));
    }
}
