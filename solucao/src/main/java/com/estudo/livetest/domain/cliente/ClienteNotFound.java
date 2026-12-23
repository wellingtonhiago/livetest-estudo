package com.estudo.livetest.domain.cliente;

import com.estudo.livetest.domain.RecursoNaoEncontradoException;

public class ClienteNotFound extends RecursoNaoEncontradoException {

    public ClienteNotFound(String id) {
        super("cliente não encontrado - " + id);
    }
}
