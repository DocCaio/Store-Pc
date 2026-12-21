package com.br.store_pc.dto;

import com.br.store_pc.domain.Service;

import java.math.BigDecimal;


public record ServiceResponse(Long id, String nome, String descricao, BigDecimal preco) {

        public static ServiceResponse from(Service s) {
                return new ServiceResponse(s.getId(), s.getNome(), s.getDescricao(), s.getPreco());
        }
}
