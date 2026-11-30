
package com.example.chegoAPI.dto.response;

import java.math.BigDecimal;

public class ItemPedidoResponseDTO {

    private Long id;
    private Long produtoId;
    private String nomeProduto;
    private String imagemProduto;
    private int quantidade;
    private BigDecimal precoUnitario;
    private BigDecimal subtotal;


    public ItemPedidoResponseDTO(Long id, Long produtoId, String nomeProduto,
                                 String imagemProduto, int quantidade,
                                 BigDecimal precoUnitario, BigDecimal subtotal) {
        this.id = id;
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto;
        this.imagemProduto = imagemProduto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.subtotal = subtotal;
    }


    public Long getId() {
        return id;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public String getImagemProduto() {
        return imagemProduto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

}
