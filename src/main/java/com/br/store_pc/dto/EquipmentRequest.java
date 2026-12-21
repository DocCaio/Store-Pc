package com.br.store_pc.dto;

import com.br.store_pc.domain.EquipmentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EquipmentRequest(
        @NotNull(message = "O tipo é obrigatório")
        EquipmentType tipo,

        @NotBlank(message = "A marca é obrigatória")
        String marca,

        @NotBlank(message = "O modelo é obrigatório")
        String modelo,
        String numeroSerie,

        @NotNull(message = "O cliente é obrigatório")
        Long clienteId

        ) {
}
