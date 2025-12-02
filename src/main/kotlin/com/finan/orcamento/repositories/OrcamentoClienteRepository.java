package com.finan.orcamento.repositories;

import com.finan.orcamento.model.OrcamentoClienteModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrcamentoClienteRepository extends JpaRepository<OrcamentoClienteModel, Long> {

    List<OrcamentoClienteModel> findByClienteId(Long clienteId);

}
