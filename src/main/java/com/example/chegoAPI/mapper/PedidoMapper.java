
package com.example.chegoAPI.mapper;

import com.example.chegoAPI.dto.request.PedidoRequestDTO;
import com.example.chegoAPI.dto.response.PedidoResponseDTO;
import com.example.chegoAPI.model.Cliente;
import com.example.chegoAPI.model.Pedido;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class PedidoMapper {

    public Pedido toEntity(PedidoRequestDTO dto, Cliente cliente) {

        Pedido pedido = new Pedido();

        pedido.setCliente(cliente);
        pedido.setDataPedido(LocalDateTime.now());
        pedido.setValorTotal(dto.getValorTotal());
        pedido.setStatus("RECEBIDO");

        return pedido;
    }

    public PedidoResponseDTO toResponse(Pedido pedido) {

        PedidoResponseDTO response = new PedidoResponseDTO(
                pedido.getId(),
                pedido.getCliente().getId(),
                pedido.getCliente().getNome(),
                pedido.getDataPedido(),
                pedido.getValorTotal(),
                pedido.getStatus()
        );

        return response;
    }
}
