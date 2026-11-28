
package com.example.chegoAPI.controller;

import com.example.chegoAPI.dto.request.ProdutoRequestDTO;
import com.example.chegoAPI.dto.response.ProdutoResponseDTO;
import com.example.chegoAPI.service.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("/produtos")
    public ResponseEntity<List<ProdutoResponseDTO>> getProdutos() {
        return ResponseEntity.ok(produtoService.getProduto());
    }

    @GetMapping("/produtos/{id}")
    public ResponseEntity<ProdutoResponseDTO> getProduto(@PathVariable Long id) {
        return ResponseEntity.ok(produtoService.getProdutoById(id));
    }

    @PostMapping("/produtos")
    public ResponseEntity<ProdutoResponseDTO> saveProduto(@RequestBody ProdutoRequestDTO produtoRequestDTO) {
        return ResponseEntity.status(201).body(produtoService.postProduto(produtoRequestDTO));
    }

    @PutMapping("/produtos/{id}")
    public ResponseEntity<ProdutoResponseDTO> updateProduto(@PathVariable Long id, @RequestBody ProdutoRequestDTO produtoRequestDTO) {
        return ResponseEntity.ok(produtoService.putProduto(id, produtoRequestDTO));
    }

    @DeleteMapping("/produtos/{id}")
    public ResponseEntity<ProdutoResponseDTO> deleteProduto(@PathVariable Long id) {
        produtoService.deleteProduto(id);
        return ResponseEntity.notFound().build();
    }
}
