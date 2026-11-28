
package com.example.chegoAPI.service;

import com.example.chegoAPI.dto.request.ProdutoRequestDTO;
import com.example.chegoAPI.dto.response.ProdutoResponseDTO;
import com.example.chegoAPI.mapper.ProdutoMapper;
import com.example.chegoAPI.model.Produto;
import com.example.chegoAPI.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper produtoMapper;

    public ProdutoService(ProdutoRepository produtoRepository, ProdutoMapper produtoMapper) {
        this.produtoRepository = produtoRepository;
        this.produtoMapper = produtoMapper;
    }

    public List<ProdutoResponseDTO> getProduto() {
        return produtoRepository.findAll()
                .stream()
                .map(produtoMapper::toResponse)
                .toList();
    }

    public ProdutoResponseDTO getProdutoById(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("produto nao encontrado"));

        return produtoMapper.toResponse(produto);
    }

    public ProdutoResponseDTO postProduto(ProdutoRequestDTO produtoRequestDTO) {
        Produto produto = produtoMapper.toEntity(produtoRequestDTO);
        Produto produtoSaved = produtoRepository.save(produto);

        return produtoMapper.toResponse(produtoSaved);
    }

    public ProdutoResponseDTO putProduto(Long id, ProdutoRequestDTO produtoRequestDTO) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("produto nao encontrado"));

        Produto produtoAtualizado = produtoMapper.toEntity(produtoRequestDTO);

        produto.setRestaurante(produtoAtualizado.getRestaurante());
        produto.setNome(produtoAtualizado.getNome());
        produto.setPreco(produtoAtualizado.getPreco());
        produto.setEstoque(produtoAtualizado.getEstoque());
        produto.setImagem(produtoAtualizado.getImagem());

        Produto produtoSaved = produtoRepository.save(produto);

        return produtoMapper.toResponse(produtoSaved);
    }

    public void deleteProduto(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("produto nao encontrado"));

        produtoRepository.delete(produto);
    }
}
