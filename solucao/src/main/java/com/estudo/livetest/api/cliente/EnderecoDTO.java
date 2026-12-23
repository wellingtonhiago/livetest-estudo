package com.estudo.livetest.api.cliente;

import com.estudo.livetest.domain.cliente.Endereco;
import jakarta.validation.constraints.NotBlank;

public record EnderecoDTO(
        @NotBlank
        String rua,
        @NotBlank
        String numero,
        String complemento) {

    public Endereco toEndereco() {
        return new Endereco(rua, numero, complemento);
    }

    public static EnderecoDTO from(Endereco endereco) {
        return new EnderecoDTO(endereco.rua(), endereco.numero(), endereco.complemento());
    }
}
