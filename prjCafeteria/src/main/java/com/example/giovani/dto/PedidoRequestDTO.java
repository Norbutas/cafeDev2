package com.example.giovani.dto;

public class PedidoRequestDTO {
    private String descricao; // [cite: 130]
    private Double valor; // [cite: 131]
    private Long clienteId; // Necessário para a regra de negócio

    public String getDescricao() { return descricao; } // [cite: 132]
    public void setDescricao(String descricao) { this.descricao = descricao; } // [cite: 135]
    public Double getValor() { return valor; } // [cite: 138]
    public void setValor(Double valor) { this.valor = valor; } // [cite: 141]
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
}