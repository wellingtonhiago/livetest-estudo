package com.estudo.livetest.domain.cliente;

import org.springframework.data.annotation.Id;

// Endereco vira subdocumento dentro do documento do cliente.
public record Cliente(@Id String id, String nome, Integer idade, Endereco endereco) {
}
