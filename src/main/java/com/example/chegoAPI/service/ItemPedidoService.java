
package com.example.chegoAPI.service;

import com.example.chegoAPI.dto.request.ItemPedidoRequestDTO;
import com.example.chegoAPI.dto.response.ItemPedidoResponseDTO;
import com.example.chegoAPI.mapper.ItemPedidoMapper;
import com.example.chegoAPI.model.ItemPedido;
import com.example.chegoAPI.model.Pedido;
import com.example.chegoAPI.model.Produto;
import com.example.chegoAPI.repository.ItemPedidoRepository;
import com.example.chegoAPI.repository.PedidoRepository;
import com.example.chegoAPI.repository.ProdutoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemPedidoService {

    private final ItemPedidoRepository itemPedidoRepository;
    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;
    private final ItemPedidoMapper itemPedidoMapper;

    public ItemPedidoService(
            ItemPedidoRepository itemPedidoRepository,
            PedidoRepository pedidoRepository,
            ProdutoRepository produtoRepository,
            ItemPedidoMapper itemPedidoMapper) {

        this.itemPedidoRepository = itemPedidoRepository;
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
        this.itemPedidoMapper = itemPedidoMapper;
    }

    // GET - Listar todos os itens
    public List<ItemPedidoResponseDTO> getItensPedido() {

        return itemPedidoRepository.findAll()
                .stream()
                .map(itemPedidoMapper::toResponseDTO)
                .toList();
    }

    // GET - Buscar item por ID
    public ItemPedidoResponseDTO getItemPedidoById(Long id) {

        ItemPedido itemPedido = itemPedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Item do pedido não encontrado"));

        return itemPedidoMapper.toResponseDTO(itemPedido);
    }

    // POST - Cadastrar item
    public ItemPedidoResponseDTO postItemPedido(
            ItemPedidoRequestDTO dto) {

        if (dto.getQuantidade() <= 0) {
            throw new RuntimeException("A quantidade deve ser maior que zero");
        }

        Pedido pedido = pedidoRepository.findById(dto.getPedidoId())
                .orElseThrow(() ->
                        new RuntimeException("Pedido não encontrado"));

        Produto produto = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() ->
                        new RuntimeException("Produto não encontrado"));

        ItemPedido itemPedido = itemPedidoMapper.toEntity(dto, produto);

        itemPedido.setPedido(pedido);

        ItemPedido itemSalvo = itemPedidoRepository.save(itemPedido);

        return itemPedidoMapper.toResponseDTO(itemSalvo);
    }

    // PUT - Atualizar item
    public ItemPedidoResponseDTO putItemPedido(
            Long id,
            ItemPedidoRequestDTO dto) {

        ItemPedido itemPedido = itemPedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Item do pedido não encontrado"));

        if (dto.getQuantidade() <= 0) {
            throw new RuntimeException("A quantidade deve ser maior que zero");
        }

        Pedido pedido = pedidoRepository.findById(dto.getPedidoId())
                .orElseThrow(() ->
                        new RuntimeException("Pedido não encontrado"));

        Produto produto = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() ->
                        new RuntimeException("Produto não encontrado"));

        itemPedido.setPedido(pedido);
        itemPedido.setProduto(produto);
        itemPedido.setQuantidade(dto.getQuantidade());
        itemPedido.setPrecoUnitario(produto.getPreco());

        ItemPedido itemAtualizado = itemPedidoRepository.save(itemPedido);

        return itemPedidoMapper.toResponseDTO(itemAtualizado);
    }

    // DELETE - Excluir item
    public void deleteItemPedido(Long id) {

        ItemPedido itemPedido = itemPedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Item do pedido não encontrado"));

        itemPedidoRepository.delete(itemPedido);
    }
}

