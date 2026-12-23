package com.estudo.livetest.domain;

// Mãe de todos os "não encontrado". Não conhece HTTP: quem traduz para 404 é a camada api.
public abstract class RecursoNaoEncontradoException extends RuntimeException {

    protected RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
