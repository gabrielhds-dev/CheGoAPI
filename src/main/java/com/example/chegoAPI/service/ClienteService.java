package com.example.chegoAPI.service;


import com.example.chegoAPI.dto.request.ClienteRequestDTO;
import com.example.chegoAPI.dto.response.ClienteResponseDTO;
import com.example.chegoAPI.mapper.ClienteMapper;
import com.example.chegoAPI.model.Cliente;
import com.example.chegoAPI.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteService(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    public List<ClienteResponseDTO> getCliente(){
        return clienteRepository.findAll()
                .stream()
                .map(clienteMapper::toResponse)
                .toList();
    }

    public ClienteResponseDTO getClienteById(Long id){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("cliente nao encontrado"));

        return clienteMapper.toResponse(cliente);
    }

    public ClienteResponseDTO postCliente(ClienteRequestDTO clienteRequestDTO){
        Cliente cliente = clienteMapper.toEntity(clienteRequestDTO);
        Cliente clienteSaved = clienteRepository.save(cliente);

        return clienteMapper.toResponse(clienteSaved);

    }

    public ClienteResponseDTO putCliente(Long id, ClienteRequestDTO clienteRequestDTO){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("cliente nao encontrado"));
        cliente.setNome(clienteRequestDTO.getNome());
        cliente.setSenha(clienteRequestDTO.getSenha());
        cliente.setEndereco(clienteRequestDTO.getEndereco());

        Cliente clienteSaved = clienteRepository.save(cliente);
        return clienteMapper.toResponse(clienteSaved);
    }

    public void deleteCliente(Long id){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("cliente nao encontrado"));

        clienteRepository.delete(cliente);
    }





}
