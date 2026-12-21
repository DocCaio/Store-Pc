package com.br.store_pc.service;

import com.br.store_pc.domain.Client;
import com.br.store_pc.dto.ClientRequest;
import com.br.store_pc.dto.ClientResponse;
import com.br.store_pc.exception.RecursoNaoEncontradoException;
import com.br.store_pc.exception.RegraNegocioException;
import com.br.store_pc.repository.ClientRepository;
import com.br.store_pc.repository.EquipmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clienteRepository;
    private final EquipmentRepository equipamentoRepository;

    public ClientService(ClientRepository clienteRepository, EquipmentRepository  equipamentoRepository) {
        this.clienteRepository = clienteRepository;
        this.equipamentoRepository = equipamentoRepository;
    }

    @jakarta.transaction.Transactional(readOnly = true)
    public List<ClientResponse> listar() {
        return clienteRepository.findAll().stream().map(ClientResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public ClientResponse buscarPorId(Long id) {
        return ClientResponse.from(buscarEntidade(id));
    }

    @Transactional
    public ClientResponse criar(ClientRequest request) {
        if (clienteRepository.existsByCpf(request.cpf())) {
            throw new RegraNegocioException("Já existe um cliente com o CPF " + request.cpf());
        }
        Client cliente = clienteRepository.save(new Client(request.nome(), request.cpf()));
        return ClientResponse.from(cliente);
    }

    @Transactional
    public ClientResponse atualizar(Long id, ClientRequest request) {
        Client cliente = buscarEntidade(id);
        if (clienteRepository.existsByCpfAndIdNot(request.cpf(), id)) {
            throw new RegraNegocioException("Já existe outro cliente com o CPF " + request.cpf());
        }
        cliente.setNome(request.nome());
        cliente.setCpf(request.cpf());
        return ClientResponse.from(cliente);
    }

    @Transactional
    public void remover(Long id) {
        Client cliente = buscarEntidade(id);
        if (equipamentoRepository.existsByClienteId(id)) {
            throw new RegraNegocioException("Não é possível remover um cliente que possui equipamentos cadastrados");
        }
        clienteRepository.delete(cliente);
    }

    private Client buscarEntidade(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente", id));
    }
}