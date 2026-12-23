package com.estudo.livetest.domain.produto;

import com.estudo.livetest.domain.RecursoNaoEncontradoException;

public class ProdutoNotFound extends RecursoNaoEncontradoException {

    public ProdutoNotFound(String id) {
        super("produto não encontrado - " + id);
    }
}
