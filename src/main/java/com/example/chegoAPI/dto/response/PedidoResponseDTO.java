
package com.example.chegoAPI.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class PedidoResponseDTO {

    private Long id;
    private Long clienteId;
    private String nomeCliente;
    private LocalDateTime dataPedido;
    private BigDecimal valorTotal;
    private String status;
    private List<ItemPedidoResponseDTO> itens;

    public PedidoResponseDTO(
            Long id,
            Long clienteId,
            String nomeCliente,
            LocalDateTime dataPedido,
            BigDecimal valorTotal,
            String status,
            List<ItemPedidoResponseDTO> itens) {

        this.id = id;
        this.clienteId = clienteId;
        this.nomeCliente = nomeCliente;
        this.dataPedido = dataPedido;
        this.valorTotal = valorTotal;
        this.status = status;
        this.itens = itens;
    }

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public LocalDateTime getDataPedido() {
        return dataPedido;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public String getStatus() {
        return status;
    }

    public List<ItemPedidoResponseDTO> getItens() {
        return itens;
    }
}
