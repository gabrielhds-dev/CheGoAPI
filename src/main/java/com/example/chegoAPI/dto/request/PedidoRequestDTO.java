
package com.example.chegoAPI.dto.request;

import java.math.BigDecimal;

public class PedidoRequestDTO {

    private Long clienteId;
    private BigDecimal valorTotal;

    public Long getClienteId() {
        return clienteId;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }
}
