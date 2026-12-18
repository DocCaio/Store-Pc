package com.br.store_pc.dto;

import com.br.store_pc.domain.Client;

public record ClientResponse (Long id, String nome , String cpf) {
    public static  ClientResponse of(Client client) {
        return new ClientResponse(client.getId(), client.getNome(), client.getCpf());

    }
}