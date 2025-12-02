package com.finan.orcamento.repositories;

import com.finan.orcamento.model.OrcamentoUsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrcamentoUsuarioRepository extends JpaRepository<OrcamentoUsuarioModel, Long> {

    List<OrcamentoUsuarioModel> findByUsuarioId(Long usuarioId);

}
