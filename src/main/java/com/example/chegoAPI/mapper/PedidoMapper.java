
package com.example.chegoAPI.mapper;

import com.example.chegoAPI.dto.request.PedidoRequestDTO;
import com.example.chegoAPI.dto.response.PedidoResponseDTO;
import com.example.chegoAPI.model.Cliente;
import com.example.chegoAPI.model.Pedido;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class PedidoMapper {

    private final ItemPedidoMapper itemPedidoMapper;

    public PedidoMapper(ItemPedidoMapper itemPedidoMapper) {
        this.itemPedidoMapper = itemPedidoMapper;
    }

    // Converte PedidoRequestDTO em Pedido
    public Pedido toEntity(PedidoRequestDTO dto, Cliente cliente) {

        Pedido pedido = new Pedido();

        pedido.setCliente(cliente);
        pedido.setDataPedido(LocalDateTime.now());
        pedido.setValorTotal(BigDecimal.ZERO);
        pedido.setStatus("RECEBIDO");

        return pedido;
    }

    // Converte Pedido em PedidoResponseDTO
    public PedidoResponseDTO toResponse(Pedido pedido) {

        return new PedidoResponseDTO(
                pedido.getId(),
                pedido.getCliente().getId(),
                pedido.getCliente().getNome(),
                pedido.getDataPedido(),
                pedido.getValorTotal(),
                pedido.getStatus(),
                pedido.getItens()
                        .stream()
                        .map(itemPedidoMapper::toResponseDTO)
                        .toList()
        );
    }
}
