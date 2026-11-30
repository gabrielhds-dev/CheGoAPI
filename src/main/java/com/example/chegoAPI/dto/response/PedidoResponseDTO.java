
package com.example.chegoAPI.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PedidoResponseDTO {

    private Long id;
    private Long clienteId;
    private String nomeCliente;
    private LocalDateTime dataPedido;
    private BigDecimal valorTotal;
    private String status;

    public PedidoResponseDTO(Long id, Long clienteId, String nomeCliente,
                             LocalDateTime dataPedido, BigDecimal valorTotal,
                             String status) {
        this.id = id;
        this.clienteId = clienteId;
        this.nomeCliente = nomeCliente;
        this.dataPedido = dataPedido;
        this.valorTotal = valorTotal;
        this.status = status;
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
}
