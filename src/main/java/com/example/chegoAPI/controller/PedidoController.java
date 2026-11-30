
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

    @GetMapping("/pedidos")
    public ResponseEntity<List<PedidoResponseDTO>> getPedidos() {
        return ResponseEntity.ok(pedidoService.getPedidos());
    }

    @GetMapping("/pedidos/{id}")
    public ResponseEntity<PedidoResponseDTO> getPedido(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.getPedidoById(id));
    }

    @PostMapping("/pedidos")
    public ResponseEntity<PedidoResponseDTO> savePedido(
            @RequestBody PedidoRequestDTO pedidoRequestDTO) {

        return ResponseEntity.status(201)
                .body(pedidoService.postPedido(pedidoRequestDTO));
    }

    @PutMapping("/pedidos/{id}")
    public ResponseEntity<PedidoResponseDTO> updatePedido(
            @PathVariable Long id,
            @RequestBody PedidoRequestDTO pedidoRequestDTO) {

        return ResponseEntity.ok(
                pedidoService.putPedido(id, pedidoRequestDTO)
        );
    }

    @DeleteMapping("/pedidos/{id}")
    public ResponseEntity<Void> deletePedido(@PathVariable Long id) {

        pedidoService.deletePedido(id);

        return ResponseEntity.noContent().build();
    }
}
