package com.example.chegoAPI.service;


import com.example.chegoAPI.dto.request.ClienteRequestDTO;
import com.example.chegoAPI.dto.response.ClienteResponseDTO;
import com.example.chegoAPI.mapper.ClienteMapper;
import com.example.chegoAPI.model.Cliente;
import com.example.chegoAPI.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import com.example.chegoAPI.dto.request.LoginRequestDTO;
import com.example.chegoAPI.dto.response.LoginResponseDTO;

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

    public LoginResponseDTO loginCliente(LoginRequestDTO loginRequestDTO) {

        // Busca o cliente pelo e-mail
        Cliente cliente = clienteRepository.findByEmail(loginRequestDTO.getEmail());

        // Verifica se o cliente existe
        if (cliente == null) {
            throw new RuntimeException("E-mail ou senha incorretos");
        }

        // Verifica se a senha está correta
        if (!cliente.getSenha().equals(loginRequestDTO.getSenha())) {
            throw new RuntimeException("E-mail ou senha incorretos");
        }

        // Retorna os dados do cliente, sem a senha
        return new LoginResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getEndereco()
        );
    }


    public ClienteResponseDTO putCliente(Long id, ClienteRequestDTO clienteRequestDTO) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("cliente nao encontrado"));

        cliente.setNome(clienteRequestDTO.getNome());
        cliente.setEndereco(clienteRequestDTO.getEndereco());

        // Só altera a senha se uma nova senha for informada
        if (clienteRequestDTO.getSenha() != null
                && !clienteRequestDTO.getSenha().isBlank()) {

            cliente.setSenha(clienteRequestDTO.getSenha());
        }

        // O e-mail permanece inalterado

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
