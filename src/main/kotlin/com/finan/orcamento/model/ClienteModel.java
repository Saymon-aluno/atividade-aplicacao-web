package com.finan.orcamento.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "cliente")
public class ClienteModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "nome_cliente")
    private String nomeCliente;

    @NotBlank
    @Column(name = "cpf")
    private String cpf;

    @JsonIgnore
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<OrcamentoClienteModel> orcamentos = new ArrayList<>();

    public ClienteModel(){}

    public ClienteModel(Long id, String nomeCliente, String cpf, List<OrcamentoClienteModel> orcamentos) {
        this.id = id;
        this.nomeCliente = nomeCliente;
        this.cpf = cpf;
        this.orcamentos = orcamentos;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getNomeCliente() { return nomeCliente; }

    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }

    public String getCpf() { return cpf; }

    public void setCpf(String cpf) { this.cpf = cpf; }

    public List<OrcamentoClienteModel> getOrcamentos() { return orcamentos; }

    public void setOrcamentos(List<OrcamentoClienteModel> orcamentos) { this.orcamentos = orcamentos; }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ClienteModel that = (ClienteModel) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return Objects.hashCode(id); }
}