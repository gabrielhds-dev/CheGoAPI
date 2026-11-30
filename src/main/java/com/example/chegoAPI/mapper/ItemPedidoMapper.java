
package com.example.chegoAPI.mapper;

import com.example.chegoAPI.dto.request.ItemPedidoRequestDTO;
import com.example.chegoAPI.dto.response.ItemPedidoResponseDTO;
import com.example.chegoAPI.model.ItemPedido;
import com.example.chegoAPI.model.Produto;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ItemPedidoMapper {

    public ItemPedido toEntity(ItemPedidoRequestDTO dto, Produto produto) {

        ItemPedido itemPedido = new ItemPedido();

        itemPedido.setProduto(produto);
        itemPedido.setQuantidade(dto.getQuantidade());

        // Guarda o preço atual do produto no momento da compra
        itemPedido.setPrecoUnitario(produto.getPreco());

        return itemPedido;
    }


    public ItemPedidoResponseDTO toResponseDTO(ItemPedido itemPedido) {

        BigDecimal subtotal = itemPedido.getPrecoUnitario()
                .multiply(BigDecimal.valueOf(itemPedido.getQuantidade()));

        return new ItemPedidoResponseDTO(
                itemPedido.getId(),
                itemPedido.getProduto().getId(),
                itemPedido.getProduto().getNome(),
                itemPedido.getProduto().getImagem(),
                itemPedido.getQuantidade(),
                itemPedido.getPrecoUnitario(),
                subtotal
        );
    }

}
