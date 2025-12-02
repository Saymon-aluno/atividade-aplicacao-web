package com.finan.orcamento.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@Entity
@Table(name="usuario")
public class UsuarioModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name="nome_usuario")
    private String nomeUsuario;

    @NotBlank
    @Column(name = "rg")
    private String rg;

    @NotBlank
    @Column(name = "cpf")
    private String cpf;

    @NotBlank
    @Column(name = "nome_mae")
    private String nomeDaMae;

    @JsonIgnore
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<OrcamentoUsuarioModel> orcamentos = new ArrayList<>();

    public UsuarioModel(){}

    public UsuarioModel(Long id, String nomeUsuario, List<OrcamentoUsuarioModel> orcamentos, String rg, String cpf, String nomeDaMae) {
        this.id = id;
        this.nomeUsuario = nomeUsuario;
        this.orcamentos = orcamentos;
        this.rg = rg;
        this.cpf = cpf;
        this.nomeDaMae = nomeDaMae;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getRg() { return rg; }

    public void setRg(String rg) { this.rg = rg;}

    public String getCpf() { return cpf; }

    public void setCpf(String cpf) { this.cpf = cpf;}

    public String getNomeDaMae() { return nomeDaMae; }

    public void setNomeDaMae(String nomeDaMae) { this.nomeDaMae = nomeDaMae;}

    public List<OrcamentoUsuarioModel> getOrcamentos() {
        return orcamentos;
    }

    public void setOrcamentos(List<OrcamentoUsuarioModel> orcamentos) {
        this.orcamentos = orcamentos;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UsuarioModel that = (UsuarioModel) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
