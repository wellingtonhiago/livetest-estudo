package com.estudo.livetest.api.cliente;

import com.estudo.livetest.domain.cliente.Endereco;
import jakarta.validation.constraints.NotBlank;

public record EnderecoDTO(
        // TODO Etapa 4: @NotBlank em rua e em numero
        String rua,
        // TODO Etapa 4: @NotBlank
        String numero,
        String complemento) {

    public Endereco toEndereco() {
        return new Endereco(rua, numero, complemento);
    }

    public static EnderecoDTO from(Endereco endereco) {
        return new EnderecoDTO(endereco.rua(), endereco.numero(), endereco.complemento());
    }
}
