
package com.example.chegoAPI.controller;

import com.example.chegoAPI.dto.request.ItemPedidoRequestDTO;
import com.example.chegoAPI.dto.response.ItemPedidoResponseDTO;
import com.example.chegoAPI.service.ItemPedidoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ItemPedidoController {

    private final ItemPedidoService itemPedidoService;

    public ItemPedidoController(ItemPedidoService itemPedidoService) {
        this.itemPedidoService = itemPedidoService;
    }

    // GET - Listar todos os itens
    @GetMapping("/itens-pedido")
    public ResponseEntity<List<ItemPedidoResponseDTO>> getItensPedido() {

        return ResponseEntity.ok(itemPedidoService.getItensPedido());
    }

    // GET - Buscar item por ID
    @GetMapping("/itens-pedido/{id}")
    public ResponseEntity<ItemPedidoResponseDTO> getItemPedido(
            @PathVariable Long id) {

        return ResponseEntity.ok(itemPedidoService.getItemPedidoById(id));
    }

    // POST - Cadastrar item
    @PostMapping("/itens-pedido")
    public ResponseEntity<ItemPedidoResponseDTO> saveItemPedido(
            @RequestBody ItemPedidoRequestDTO dto) {

        return ResponseEntity.status(201)
                .body(itemPedidoService.postItemPedido(dto));
    }

    // PUT - Atualizar item
    @PutMapping("/itens-pedido/{id}")
    public ResponseEntity<ItemPedidoResponseDTO> updateItemPedido(
            @PathVariable Long id,
            @RequestBody ItemPedidoRequestDTO dto) {

        return ResponseEntity.ok(
                itemPedidoService.putItemPedido(id, dto));
    }

    // DELETE - Excluir item
    @DeleteMapping("/itens-pedido/{id}")
    public ResponseEntity<Void> deleteItemPedido(
            @PathVariable Long id) {

        itemPedidoService.deleteItemPedido(id);

        return ResponseEntity.noContent().build();
    }
}
