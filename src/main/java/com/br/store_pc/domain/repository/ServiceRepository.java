package com.br.store_pc.domain.repository;

import com.br.store_pc.domain.Service;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<Service, Long> {
    boolean existsByNomeIgnoreCase(String nome);
    boolean existsByCpfIgnoreCaseAndNot (String nome, Long id);
}
