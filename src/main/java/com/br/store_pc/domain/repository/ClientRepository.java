package com.br.store_pc.domain.repository;

import com.br.store_pc.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
    boolean existsByCpf(String Cpf);
    boolean existsByCpfAndIdNot(String cpf,Long id);
}
}
