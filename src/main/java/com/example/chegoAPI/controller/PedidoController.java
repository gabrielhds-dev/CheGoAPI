
package com.example.chegoAPI.controller;

import com.example.chegoAPI.dto.request.PedidoRequestDTO;
import com.example.chegoAPI.dto.response.PedidoResponseDTO;
import com.example.chegoAPI.service.PedidoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // GET - Listar todos os pedidos
    @GetMapping("/pedidos")
    public ResponseEntity<List<PedidoResponseDTO>> getPedidos() {

        return ResponseEntity.ok(pedidoService.getPedidos());
    }

    // GET - Buscar pedido por ID
    @GetMapping("/pedidos/{id}")
    public ResponseEntity<PedidoResponseDTO> getPedido(
            @PathVariable Long id) {

        return ResponseEntity.ok(pedidoService.getPedidoById(id));
    }

    // POST - Criar pedido
    @PostMapping("/pedidos")
    public ResponseEntity<PedidoResponseDTO> savePedido(
            @RequestBody PedidoRequestDTO pedidoRequestDTO) {

        return ResponseEntity.status(201)
                .body(pedidoService.postPedido(pedidoRequestDTO));
    }

    // PUT - Atualizar pedido
    @PutMapping("/pedidos/{id}")
    public ResponseEntity<PedidoResponseDTO> updatePedido(
            @PathVariable Long id,
            @RequestBody PedidoRequestDTO pedidoRequestDTO) {

        return ResponseEntity.ok(
                pedidoService.putPedido(id, pedidoRequestDTO));
    }

    // DELETE - Excluir pedido
    @DeleteMapping("/pedidos/{id}")
    public ResponseEntity<Void> deletePedido(
            @PathVariable Long id) {

        pedidoService.deletePedido(id);

        return ResponseEntity.noContent().build();
    }
}
