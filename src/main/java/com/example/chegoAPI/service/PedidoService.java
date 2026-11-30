
package com.example.chegoAPI.service;

import com.example.chegoAPI.dto.request.PedidoRequestDTO;
import com.example.chegoAPI.dto.response.PedidoResponseDTO;
import com.example.chegoAPI.mapper.PedidoMapper;
import com.example.chegoAPI.model.Cliente;
import com.example.chegoAPI.model.Pedido;
import com.example.chegoAPI.repository.ClienteRepository;
import com.example.chegoAPI.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final PedidoMapper pedidoMapper;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteRepository clienteRepository,
                         PedidoMapper pedidoMapper) {

        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.pedidoMapper = pedidoMapper;
    }

    public List<PedidoResponseDTO> getPedidos() {

        return pedidoRepository.findAll()
                .stream()
                .map(pedidoMapper::toResponse)
                .toList();
    }

    public PedidoResponseDTO getPedidoById(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("pedido nao encontrado"));

        return pedidoMapper.toResponse(pedido);
    }

    public PedidoResponseDTO postPedido(PedidoRequestDTO pedidoRequestDTO) {

        Cliente cliente = clienteRepository.findById(
                pedidoRequestDTO.getClienteId()
        ).orElseThrow(() ->
                new RuntimeException("cliente nao encontrado"));

        Pedido pedido = pedidoMapper.toEntity(pedidoRequestDTO, cliente);

        Pedido pedidoSaved = pedidoRepository.save(pedido);

        return pedidoMapper.toResponse(pedidoSaved);
    }

    public PedidoResponseDTO putPedido(Long id, PedidoRequestDTO pedidoRequestDTO) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("pedido nao encontrado"));

        Cliente cliente = clienteRepository.findById(
                pedidoRequestDTO.getClienteId()
        ).orElseThrow(() ->
                new RuntimeException("cliente nao encontrado"));

        pedido.setCliente(cliente);
        pedido.setValorTotal(pedidoRequestDTO.getValorTotal());

        Pedido pedidoSaved = pedidoRepository.save(pedido);

        return pedidoMapper.toResponse(pedidoSaved);
    }

    public void deletePedido(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("pedido nao encontrado"));

        pedidoRepository.delete(pedido);
    }
}
