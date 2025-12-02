package com.finan.orcamento.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.finan.orcamento.model.enums.IcmsEstados;
import jakarta.persistence.*;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name="orcamento_usuario")
public class OrcamentoUsuarioModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private IcmsEstados icmsEstados;


    @Column(name="valor_orcamento_usuario")
    private BigDecimal valorOrcamentoUsuario;

    @Column(name="valor_icms")
    private BigDecimal valorICMS;

    @ManyToOne
    @JsonIgnoreProperties("orcamentos")
    @JoinColumn(name="usuario_id")
    private UsuarioModel usuario;

    public void calcularIcms() {
        this.valorICMS = this.icmsEstados.getStrategy().calcular(this.valorOrcamentoUsuario);
    }

    public OrcamentoUsuarioModel(){}

    public OrcamentoUsuarioModel(Long id, IcmsEstados icmsEstados, @NotNull BigDecimal valorOrcamentoUsuario, BigDecimal valorICMS, UsuarioModel usuario) {
        this.id = id;
        this.icmsEstados = icmsEstados;
        this.valorOrcamentoUsuario = valorOrcamentoUsuario;
        this.valorICMS = valorICMS;
        this.usuario = usuario;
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


    public BigDecimal getValorOrcamentoUsuario() {
        return valorOrcamentoUsuario;
    }

    public void setValorOrcamentoUsuario(@NotNull BigDecimal valorOrcamentoUsuario) {
        this.valorOrcamentoUsuario = valorOrcamentoUsuario;
    }

    public BigDecimal getValorICMS() {
        return valorICMS;
    }

    public void setValorICMS(BigDecimal valorICMS) {
        this.valorICMS = valorICMS;
    }

    public UsuarioModel getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioModel usuario) {
        this.usuario = usuario;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrcamentoUsuarioModel that = (OrcamentoUsuarioModel) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
