package com.estudo.livetest.api.exception;

import com.estudo.livetest.domain.RecursoNaoEncontradoException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

// Um lugar só para traduzir erro -> HTTP. Substitui os try/catch repetidos dos controllers.
// Estender ResponseEntityExceptionHandler mantém 405, 415, JSON inválido etc. com o status certo.
// TODO Etapa 4: anote a classe com @RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ProblemDetail naoEncontrado(RecursoNaoEncontradoException ex) {
        // TODO Etapa 4: ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, mensagem da exceção)
        throw new UnsupportedOperationException("Etapa 4: escreva este método");
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail inesperado(Exception ex) {
        // TODO Etapa 4: logue com LOGGER.error e devolva 500 com texto genérico (nunca vaze a mensagem
        //    interna)
        throw new UnsupportedOperationException("Etapa 4: escreva este método");
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        // TODO Etapa 4: monte a lista "campo: mensagem" com ex.getBindingResult().getFieldErrors(),
        //    guarde com body.setProperty("erros", lista) e devolva 400
        throw new UnsupportedOperationException("Etapa 4: escreva este método");
    }
}
