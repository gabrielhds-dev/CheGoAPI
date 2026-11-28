package com.example.chegoAPI.controller;

import com.example.chegoAPI.dto.request.RestauranteRequestDTO;
import com.example.chegoAPI.dto.response.ClienteResponseDTO;
import com.example.chegoAPI.dto.response.RestauranteResponseDTO;
import com.example.chegoAPI.model.Restaurante;
import com.example.chegoAPI.service.RestauranteService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RestauranteController {
    private RestauranteService restauranteService;

    public RestauranteController(RestauranteService restauranteService) {
        this.restauranteService = restauranteService;
    }

    @GetMapping("/restaurantes")
    public ResponseEntity<List<RestauranteResponseDTO>> getClientes(){
        return ResponseEntity.ok(restauranteService.getRestaurantes());
    }

    @GetMapping("/restaurantes/{id}")
    public ResponseEntity<RestauranteResponseDTO> getRestaurantes(@PathVariable Long id){
        return ResponseEntity.ok(restauranteService.getRestauranteById(id));
    }

    @PostMapping("/restaurantes")
    public ResponseEntity<RestauranteResponseDTO> postRestaurante(@RequestBody RestauranteRequestDTO restauranteRequestDTO){
        return ResponseEntity.status(201).body(restauranteService.postRestaurante(restauranteRequestDTO));
    }


    @PutMapping("/restaurantes/{id}")
    public ResponseEntity<RestauranteResponseDTO> putRestaurantes(@PathVariable Long id, @RequestBody RestauranteRequestDTO restauranteRequestDTO){
        return ResponseEntity.ok().body(restauranteService.putRestaurantes(id, restauranteRequestDTO));
    }

    @DeleteMapping("/restaurantes/{id}")
    public ResponseEntity<RestauranteResponseDTO> deleteRestaurante(@PathVariable Long id){
        restauranteService.deleteRestaurante(id);
        return ResponseEntity.notFound().build();
    }

}
