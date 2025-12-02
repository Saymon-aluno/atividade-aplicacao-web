package com.finan.orcamento.DTO;

import java.math.BigDecimal;

public class ClienteRelatorioDTO {
    private String nomeCliente;
    private BigDecimal somaOrcamentos;

    public ClienteRelatorioDTO(String nomeCliente, BigDecimal somaOrcamentos) {
        this.nomeCliente = nomeCliente;
        this.somaOrcamentos = somaOrcamentos;
    }

    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }

    public BigDecimal getSomaOrcamentos() { return somaOrcamentos; }
    public void setSomaOrcamentos(BigDecimal somaOrcamentos) { this.somaOrcamentos = somaOrcamentos; }
}
