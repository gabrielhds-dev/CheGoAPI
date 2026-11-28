package com.example.chegoAPI.service;

import com.example.chegoAPI.dto.request.ClienteRequestDTO;
import com.example.chegoAPI.dto.request.RestauranteRequestDTO;
import com.example.chegoAPI.dto.response.ClienteResponseDTO;
import com.example.chegoAPI.dto.response.RestauranteResponseDTO;
import com.example.chegoAPI.mapper.RestauranteMapper;
import com.example.chegoAPI.model.Cliente;
import com.example.chegoAPI.model.Restaurante;
import com.example.chegoAPI.repository.RestauranteRepository;
import jakarta.persistence.Entity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestauranteService {
    private final RestauranteRepository restauranteRepository;
    private final RestauranteMapper restauranteMapper;

    public RestauranteService(RestauranteRepository restauranteRepository, RestauranteMapper restauranteMapper) {
        this.restauranteRepository = restauranteRepository;
        this.restauranteMapper = restauranteMapper;
    }

    public List<RestauranteResponseDTO> getRestaurantes() {
        return restauranteRepository.findAll()
                .stream()
                .map(restauranteMapper::toResponse)
                .toList();

    }

    public RestauranteResponseDTO getRestauranteById(Long id) {
        Restaurante restaurante = restauranteRepository.findById(id)
                .orElseThrow(() ->
                        new  RuntimeException("restaurante nao encontrado"));
        return restauranteMapper.toResponse(restaurante);
    }

    public RestauranteResponseDTO postRestaurante(RestauranteRequestDTO restauranteRequestDTO) {
        Restaurante restaurante = restauranteMapper.toEntity(restauranteRequestDTO);
        Restaurante restauranteSaved = restauranteRepository.save(restaurante);

        return restauranteMapper.toResponse(restauranteSaved);
    }


    public RestauranteResponseDTO putRestaurantes(Long id, RestauranteRequestDTO  restauranteRequestDTO) {
        Restaurante restaurante = restauranteRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("restaurante nao encontrado"));
        restaurante.setNome(restauranteRequestDTO.getNome());
        restaurante.setImagem(restauranteRequestDTO.getImagem());

        Restaurante restauranteSaved = restauranteRepository.save(restaurante);
        return restauranteMapper.toResponse(restauranteSaved);
    }

    public void deleteRestaurante(Long id){
        Restaurante restaurante = restauranteRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("restaurante nao encontrado"));
        restauranteRepository.delete(restaurante);
    }

}
