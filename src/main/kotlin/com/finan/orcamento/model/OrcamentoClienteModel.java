package com.finan.orcamento.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.finan.orcamento.model.enums.IcmsEstados;
import jakarta.persistence.*;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name="orcamento_cliente")
public class OrcamentoClienteModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private IcmsEstados icmsEstados;


    @Column(name="valor_orcamento_cliente")
    private BigDecimal valorOrcamentoCliente;

    @Column(name="valor_icms")
    private BigDecimal valorICMS;

    @ManyToOne
    @JsonIgnoreProperties("orcamentos")
    @JoinColumn(name="cliente_id")
    private ClienteModel cliente;

    public void calcularIcms() {
        this.valorICMS = this.icmsEstados.getStrategy().calcular(this.valorOrcamentoCliente);
    }

    public OrcamentoClienteModel(){}

    public OrcamentoClienteModel(Long id, IcmsEstados icmsEstados, @NotNull BigDecimal valorOrcamentoCliente, BigDecimal valorICMS, ClienteModel cliente) {
        this.id = id;
        this.icmsEstados = icmsEstados;
        this.valorOrcamentoCliente = valorOrcamentoCliente;
        this.valorICMS = valorICMS;
        this.cliente = cliente;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public IcmsEstados getIcmsEstados() {
        return icmsEstados;
    }

    public void setIcmsEstados(IcmsEstados icmsEstados) {
        this.icmsEstados = icmsEstados;
    }


    public BigDecimal getValorOrcamentoCliente() {
        return valorOrcamentoCliente;
    }

    public void setValorOrcamentoCliente(@NotNull BigDecimal valorOrcamentoCliente) {
        this.valorOrcamentoCliente = valorOrcamentoCliente;
    }

    public BigDecimal getValorICMS() {
        return valorICMS;
    }

    public void setValorICMS(BigDecimal valorICMS) {
        this.valorICMS = valorICMS;
    }

    public ClienteModel getCliente() {
        return cliente;
    }

    public void setCliente(ClienteModel cliente) {
        this.cliente = cliente;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrcamentoClienteModel that = (OrcamentoClienteModel) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
