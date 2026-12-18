package com.br.store_pc.domain.repository;

import com.br.store_pc.domain.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipmentRepository  extends JpaRepository<Equipment, Long> {
    boolean existsByNomeIgnoreCase(String nome);
    boolean existsByCpfIgnoreCaseAndNot (String nome, Long id);


}
