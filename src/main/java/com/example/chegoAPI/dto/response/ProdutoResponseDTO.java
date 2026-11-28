package com.example.chegoAPI.dto.response;


import java.math.BigDecimal;

public class ProdutoResponseDTO {
    private Long id;
    private Long restaurante;
    private String nome;
    private BigDecimal preco;
    private int estoque;
    private String imagem;

    public ProdutoResponseDTO(Long id, Long restaurante, String nome, BigDecimal preco, int estoque, String imagem) {
        this.id = id;
        this.restaurante = restaurante;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.imagem = imagem;
    }

    public Long getId() {
        return id;
    }

    public Long getRestaurante() {
        return restaurante;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public String getImagem() {
        return imagem;
    }
}
