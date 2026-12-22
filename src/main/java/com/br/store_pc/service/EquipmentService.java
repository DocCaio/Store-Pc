package com.br.store_pc.service;


import com.br.store_pc.domain.Client;
import com.br.store_pc.domain.Equipment;
import com.br.store_pc.dto.EquipmentRequest;
import com.br.store_pc.dto.EquipmentResponse;
import com.br.store_pc.exception.RecursoNaoEncontradoException;
import com.br.store_pc.repository.ClientRepository;
import com.br.store_pc.repository.EquipmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentService {
    private final EquipmentRepository equipamentoRepository;
    private final ClientRepository clienteRepository;

    public EquipmentService(EquipmentRepository equipamentoRepository, ClientRepository clienteRepository) {
        this.equipamentoRepository = equipamentoRepository;
        this.clienteRepository = clienteRepository;
    }

    @Transactional(readOnly = true)
    public List<EquipmentResponse> listar() {
        return equipamentoRepository.findAll().stream().map(EquipmentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<EquipmentResponse> listarPorCliente(Long clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new RecursoNaoEncontradoException("Cliente", clienteId);
        }
        return equipamentoRepository.findByClienteId(clienteId).stream().map(EquipmentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public EquipmentResponse buscarPorId(Long id) {
        return EquipmentResponse.from(buscarEntidade(id));
    }

    @Transactional
    public EquipmentResponse criar(EquipmentRequest request) {
        Client cliente = buscarCliente(request.clienteId());
        Equipment equipamento = new Equipment(
                request.tipo(), request.marca(), request.modelo(), request.numeroSerie(), cliente);
        return EquipmentResponse.from(equipamentoRepository.save(equipamento));
    }

    @Transactional
    public EquipmentResponse atualizar(Long id, EquipmentRequest request) {
        Equipment equipamento = buscarEntidade(id);
        equipamento.setCliente(buscarCliente(request.clienteId()));
        equipamento.setTipo(request.tipo());
        equipamento.setMarca(request.marca());
        equipamento.setModelo(request.modelo());
        equipamento.setNumeroSerie(request.numeroSerie());
        return EquipmentResponse.from(equipamento);
    }

    @Transactional
    public void remover(Long id) {
        equipamentoRepository.delete(buscarEntidade(id));
    }

    private Equipment buscarEntidade(Long id) {
        return equipamentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Equipamento", id));
    }

    private Client buscarCliente(Long clienteId) {
        return clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente", clienteId));
    }
}