package com.br.store_pc.service;

import com.br.store_pc.domain.Service;
import com.br.store_pc.dto.ServiceRequest;
import com.br.store_pc.dto.ServiceResponse;
import com.br.store_pc.exception.RecursoNaoEncontradoException;
import com.br.store_pc.exception.RegraNegocioException;
import com.br.store_pc.repository.ServiceRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@org.springframework.stereotype.Service
public class ServicoService {

    private final ServiceRepository servicoRepository;

    public ServicoService(ServiceRepository servicoRepository) {
        this.servicoRepository = servicoRepository;
    }

    @Transactional(readOnly = true)
    public List<ServiceResponse> listar() {
        return servicoRepository.findAll().stream().map(ServiceResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public ServiceResponse buscarPorId(Long id) {
        return ServiceResponse.from(buscarEntidade(id));
    }

    @Transactional
    public ServiceResponse criar(ServiceRequest request) {
        if (servicoRepository.existsByNomeIgnoreCase(request.nome())) {
            throw new RegraNegocioException("Já existe um serviço com o nome \"" + request.nome() + "\"");
        }
        Service servico = servicoRepository.save(
                new Service(request.nome(), request.descricao(), request.preco()));
        return ServiceResponse.from(servico);
    }

    @Transactional
    public ServiceResponse atualizar(Long id, ServiceRequest request) {
        Service servico = buscarEntidade(id);
        if (servicoRepository.existsByNomeIgnoreCaseAndIdNot(request.nome(), id)) {
            throw new RegraNegocioException("Já existe outro serviço com o nome \"" + request.nome() + "\"");
        }
        servico.setNome(request.nome());
        servico.setDescricao(request.descricao());
        servico.setPreco(request.preco());
        return ServiceResponse.from(servico);
    }

    @Transactional
    public void remover(Long id) {
        servicoRepository.delete(buscarEntidade(id));
    }

    private Service buscarEntidade(Long id) {
        return servicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Serviço", id));
    }
}