
package com.example.chegoAPI.repository;

import com.example.chegoAPI.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
