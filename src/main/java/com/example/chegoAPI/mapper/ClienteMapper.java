package com.example.chegoAPI.mapper;

import com.example.chegoAPI.dto.request.ClienteRequestDTO;
import com.example.chegoAPI.dto.response.ClienteResponseDTO;
import com.example.chegoAPI.model.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public Cliente toEntity(ClienteRequestDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNome(dto.getNome());
        cliente.setEmail(dto.getEmail());
        cliente.setSenha(dto.getSenha());
        cliente.setEndereco(dto.getEndereco());

        return cliente;
    }

    public ClienteResponseDTO toResponse(Cliente cliente) {
        ClienteResponseDTO response = new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getEndereco()
        );

        return response;
    }


}
