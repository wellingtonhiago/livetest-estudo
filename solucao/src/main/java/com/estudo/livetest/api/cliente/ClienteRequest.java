package com.estudo.livetest.api.cliente;

import com.estudo.livetest.domain.cliente.Cliente;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

// O original tem Create e Update idênticos. Enquanto forem iguais, um só basta.
public record ClienteRequest(
        @NotBlank
        String nome,
        @NotNull @PositiveOrZero
        Integer idade,
        @NotNull @Valid
        EnderecoDTO enderecoDTO) {

    public Cliente toCliente(String id) {
        return new Cliente(id, nome, idade, enderecoDTO.toEndereco());
    }
}
