package com.estudo.livetest.domain.venda;

import com.estudo.livetest.domain.RecursoNaoEncontradoException;

public class VendaNotFound extends RecursoNaoEncontradoException {

    public VendaNotFound(String id) {
        super("venda não encontrada - " + id);
    }
}
