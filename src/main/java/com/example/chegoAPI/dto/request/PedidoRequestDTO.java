
package com.example.chegoAPI.dto.request;

import java.util.List;

public class PedidoRequestDTO {

    private Long clienteId;
    private List<ItemPedidoRequestDTO> itens;

    public PedidoRequestDTO() {}

    public PedidoRequestDTO(Long clienteId, List<ItemPedidoRequestDTO> itens) {
        this.clienteId = clienteId;
        this.itens = itens;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public List<ItemPedidoRequestDTO> getItens() {
        return itens;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public void setItens(List<ItemPedidoRequestDTO> itens) {
        this.itens = itens;
    }
}
