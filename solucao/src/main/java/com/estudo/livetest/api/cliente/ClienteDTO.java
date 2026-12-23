package com.estudo.livetest.api.cliente;

import com.estudo.livetest.domain.cliente.Cliente;

import java.util.List;

// O DTO conhece o domínio; o domínio NÃO conhece o DTO.
public record ClienteDTO(String id, String nome, Integer idade, EnderecoDTO enderecoDTO) {

    public static ClienteDTO from(Cliente cliente) {
        return new ClienteDTO(
                cliente.id(),
                cliente.nome(),
                cliente.idade(),
                EnderecoDTO.from(cliente.endereco()));
    }

    public static List<ClienteDTO> from(List<Cliente> clientes) {
        return clientes.stream().map(ClienteDTO::from).toList();
    }
}
