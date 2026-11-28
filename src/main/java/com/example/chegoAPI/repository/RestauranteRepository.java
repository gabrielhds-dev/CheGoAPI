package com.example.chegoAPI.repository;

import com.example.chegoAPI.model.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestauranteRepository extends JpaRepository<Restaurante, Long> {
    boolean existsByNome(String nome);
    Restaurante findByNome(String nome);
}
