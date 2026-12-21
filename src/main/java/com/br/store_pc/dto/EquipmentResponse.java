package com.br.store_pc.dto;

import com.br.store_pc.domain.Equipment;
import com.br.store_pc.domain.EquipmentType;

public record EquipmentResponse(
        Long id,
        EquipmentType tipo,
        String marca,
        String modelo,
        String numeroSerie,
        Long clienteId
) {
    public static EquipmentResponse from(Equipment e) {
        return new EquipmentResponse(
                e.getId(), e.getTipo(), e.getMarca(), e.getModelo(), e.getNumeroSerie(), e.getCliente().getId());
    }
}
