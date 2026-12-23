package com.estudo.livetest.api.cliente;

import com.estudo.livetest.domain.cliente.Cliente;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

// O original tem Create e Update idênticos. Enquanto forem iguais, um só basta.
public record ClienteRequest(
        // TODO Etapa 4: @NotBlank
        String nome,
        // TODO Etapa 4: @NotNull e @PositiveOrZero
        Integer idade,
        // TODO Etapa 4: @NotNull e @Valid (o @Valid faz a validação entrar no objeto de dentro)
        EnderecoDTO enderecoDTO) {

    public Cliente toCliente(String id) {
        // TODO Etapa 3: new Cliente(id, nome, idade, enderecoDTO.toEndereco())
        throw new UnsupportedOperationException("Etapa 3: escreva este método");
    }
}
