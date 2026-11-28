package com.example.chegoAPI.dto.request;

import java.math.BigDecimal;

public class ProdutoRequestDTO {
    private Long restaurante;
    private String nome;
    private BigDecimal preco;
    private int estoque;
    private String imagem;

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

    public void setRestaurante(Long restaurante) {
        this.restaurante = restaurante;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

}
