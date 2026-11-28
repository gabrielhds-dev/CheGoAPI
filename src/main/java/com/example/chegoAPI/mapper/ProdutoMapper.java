package com.example.chegoAPI.mapper;

import com.example.chegoAPI.dto.request.ProdutoRequestDTO;
import com.example.chegoAPI.dto.response.ProdutoResponseDTO;
import com.example.chegoAPI.model.Produto;
import com.example.chegoAPI.model.Restaurante;
import com.example.chegoAPI.repository.RestauranteRepository;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {

    private final RestauranteRepository restauranteRepository;

    public ProdutoMapper(RestauranteRepository restauranteRepository) {
        this.restauranteRepository = restauranteRepository;
    }

    public Produto toEntity(ProdutoRequestDTO dto) {

        if (dto.getRestaurante() == null) {
            throw new RuntimeException("O ID do restaurante não foi informado");
        }

        Produto produto = new Produto();

        Restaurante restaurante = restauranteRepository.findById(dto.getRestaurante())
                .orElseThrow(() -> new RuntimeException("Restaurante não encontrado"));

        produto.setRestaurante(restaurante);
        produto.setNome(dto.getNome());
        produto.setPreco(dto.getPreco());
        produto.setEstoque(dto.getEstoque());
        produto.setImagem(dto.getImagem());

        return produto;
    }

    public ProdutoResponseDTO toResponse(Produto produto) {

        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getRestaurante().getId(),
                produto.getNome(),
                produto.getPreco(),
                produto.getEstoque(),
                produto.getImagem()
        );
    }
}