
package com.example.chegoAPI.service;

import com.example.chegoAPI.dto.request.PedidoRequestDTO;
import com.example.chegoAPI.dto.request.ItemPedidoRequestDTO;
import com.example.chegoAPI.dto.response.PedidoResponseDTO;

import com.example.chegoAPI.mapper.PedidoMapper;
import com.example.chegoAPI.mapper.ItemPedidoMapper;

import com.example.chegoAPI.model.Cliente;
import com.example.chegoAPI.model.Pedido;
import com.example.chegoAPI.model.Produto;
import com.example.chegoAPI.model.ItemPedido;

import com.example.chegoAPI.repository.ClienteRepository;
import com.example.chegoAPI.repository.PedidoRepository;
import com.example.chegoAPI.repository.ProdutoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;
    private final PedidoMapper pedidoMapper;
    private final ItemPedidoMapper itemPedidoMapper;

    public PedidoService(
            PedidoRepository pedidoRepository,
            ClienteRepository clienteRepository,
            ProdutoRepository produtoRepository,
            PedidoMapper pedidoMapper,
            ItemPedidoMapper itemPedidoMapper) {

        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
        this.pedidoMapper = pedidoMapper;
        this.itemPedidoMapper = itemPedidoMapper;
    }

    // GET - Listar todos os pedidos
    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> getPedidos() {

        return pedidoRepository.findAll()
                .stream()
                .map(pedidoMapper::toResponse)
                .toList();
    }

    // GET - Buscar pedido por ID
    @Transactional(readOnly = true)
    public PedidoResponseDTO getPedidoById(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Pedido não encontrado"));

        return pedidoMapper.toResponse(pedido);
    }

    // POST - Criar pedido com seus itens
    @Transactional
    public PedidoResponseDTO postPedido(PedidoRequestDTO dto) {

        if (dto.getItens() == null || dto.getItens().isEmpty()) {
            throw new RuntimeException("O pedido precisa ter pelo menos um item");
        }

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() ->
                        new RuntimeException("Cliente não encontrado"));

        Pedido pedido = pedidoMapper.toEntity(dto, cliente);

        BigDecimal valorTotal = BigDecimal.ZERO;

        for (ItemPedidoRequestDTO itemDTO : dto.getItens()) {

            if (itemDTO.getQuantidade() <= 0) {
                throw new RuntimeException("A quantidade deve ser maior que zero");
            }

            Produto produto = produtoRepository.findById(itemDTO.getProdutoId())
                    .orElseThrow(() ->
                            new RuntimeException("Produto não encontrado"));

            ItemPedido item = itemPedidoMapper.toEntity(itemDTO, produto);

            pedido.adicionarItem(item);

            BigDecimal subtotal = produto.getPreco()
                    .multiply(BigDecimal.valueOf(itemDTO.getQuantidade()));

            valorTotal = valorTotal.add(subtotal);
        }

        pedido.setValorTotal(valorTotal);

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        return pedidoMapper.toResponse(pedidoSalvo);
    }

    // PUT - Atualizar pedido e seus itens
    @Transactional
    public PedidoResponseDTO putPedido(Long id, PedidoRequestDTO dto) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Pedido não encontrado"));

        if (dto.getItens() == null || dto.getItens().isEmpty()) {
            throw new RuntimeException("O pedido precisa ter pelo menos um item");
        }

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() ->
                        new RuntimeException("Cliente não encontrado"));

        pedido.setCliente(cliente);

        // Remove os itens antigos
        pedido.getItens().clear();

        BigDecimal valorTotal = BigDecimal.ZERO;

        // Adiciona os novos itens
        for (ItemPedidoRequestDTO itemDTO : dto.getItens()) {

            if (itemDTO.getQuantidade() <= 0) {
                throw new RuntimeException("A quantidade deve ser maior que zero");
            }

            Produto produto = produtoRepository.findById(itemDTO.getProdutoId())
                    .orElseThrow(() ->
                            new RuntimeException("Produto não encontrado"));

            ItemPedido item = itemPedidoMapper.toEntity(itemDTO, produto);

            pedido.adicionarItem(item);

            BigDecimal subtotal = produto.getPreco()
                    .multiply(BigDecimal.valueOf(itemDTO.getQuantidade()));

            valorTotal = valorTotal.add(subtotal);
        }

        pedido.setValorTotal(valorTotal);

        Pedido pedidoAtualizado = pedidoRepository.save(pedido);

        return pedidoMapper.toResponse(pedidoAtualizado);
    }

    // DELETE - Excluir pedido
    @Transactional
    public void deletePedido(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Pedido não encontrado"));

        pedidoRepository.delete(pedido);
    }
}
