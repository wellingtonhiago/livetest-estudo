package com.estudo.livetest.api.cliente;

import com.estudo.livetest.domain.cliente.Cliente;

import java.util.List;

// O DTO conhece o domínio; o domínio NÃO conhece o DTO.
public record ClienteDTO(String id, String nome, Integer idade, EnderecoDTO enderecoDTO) {

    public static ClienteDTO from(Cliente cliente) {
        // TODO Etapa 3: monte o ClienteDTO a partir do Cliente (use EnderecoDTO.from para o endereço)
        throw new UnsupportedOperationException("Etapa 3: escreva este método");
    }

    public static List<ClienteDTO> from(List<Cliente> clientes) {
        // TODO Etapa 3: clientes.stream().map(ClienteDTO::from).toList()
        throw new UnsupportedOperationException("Etapa 3: escreva este método");
    }
}
