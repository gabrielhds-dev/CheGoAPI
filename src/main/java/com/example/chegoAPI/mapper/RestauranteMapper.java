package com.example.chegoAPI.mapper;

import com.example.chegoAPI.dto.request.RestauranteRequestDTO;
import com.example.chegoAPI.dto.response.RestauranteResponseDTO;
import com.example.chegoAPI.model.Restaurante;
import org.springframework.stereotype.Component;

@Component
public class RestauranteMapper {

    public Restaurante toEntity(RestauranteRequestDTO restauranteRequestDTO) {
        Restaurante restaurante = new Restaurante();
        restaurante.setNome(restauranteRequestDTO.getNome());
        restaurante.setImagem(restauranteRequestDTO.getImagem());

        return restaurante;
    }

    public RestauranteResponseDTO toResponse(Restaurante restaurante) {
        RestauranteResponseDTO restauranteResponseDTO = new RestauranteResponseDTO(
                restaurante.getId(), restaurante.getNome(), restaurante.getImagem()
        );

        return restauranteResponseDTO;
    }
}
