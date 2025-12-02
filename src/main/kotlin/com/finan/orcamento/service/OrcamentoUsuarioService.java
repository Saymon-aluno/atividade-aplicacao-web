package com.finan.orcamento.service;

import com.finan.orcamento.model.OrcamentoUsuarioModel;
import com.finan.orcamento.repositories.OrcamentoUsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrcamentoUsuarioService {
    @Autowired
    private OrcamentoUsuarioRepository orcamentoUsuarioRepository;

    public List<OrcamentoUsuarioModel> buscarCadastro(){
        return orcamentoUsuarioRepository.findAll();
    }
    public OrcamentoUsuarioModel buscaId(Long id){
        Optional<OrcamentoUsuarioModel>obj= orcamentoUsuarioRepository.findById(id);
        if (obj.isPresent()) {
            return obj.get();
        } else {
            throw new RuntimeException("Orçamento não encontrado");
        }
    }
    public OrcamentoUsuarioModel cadastrarOrcamento(OrcamentoUsuarioModel orcamentoUsuarioModel){
        //calcula ICMS
        //calculoICMS(orcamentoUsuarioModel)
        orcamentoUsuarioModel.calcularIcms();
        return orcamentoUsuarioRepository.save(orcamentoUsuarioModel);
    }

    public OrcamentoUsuarioModel atualizaCadastro(OrcamentoUsuarioModel orcamentoUsuarioModel, Long id){
        OrcamentoUsuarioModel newOrcamentoUsuarioModel = buscaId(id);
        //calcula ICMS
        //calculoICMS(orcamentoModel);
       newOrcamentoUsuarioModel.setValorOrcamentoUsuario(orcamentoUsuarioModel.getValorOrcamentoUsuario());
       newOrcamentoUsuarioModel.setValorICMS(orcamentoUsuarioModel.getValorICMS());
       newOrcamentoUsuarioModel.setUsuario(orcamentoUsuarioModel.getUsuario());
       newOrcamentoUsuarioModel.setIcmsEstados(orcamentoUsuarioModel.getIcmsEstados());
       newOrcamentoUsuarioModel.calcularIcms();
        return orcamentoUsuarioRepository.save(newOrcamentoUsuarioModel);
    }
    public void deletaOrcamento(Long id){
        orcamentoUsuarioRepository.deleteById(id);
    }

    public List<OrcamentoUsuarioModel> buscarPorUsuario(Long usuarioId) {
        return orcamentoUsuarioRepository.findByUsuarioId(usuarioId);
    }

    //funções
    //Função calcula ICMS
   /* public void calculoICMS(OrcamentoModel orcamentoModel) {
        BigDecimal valorOrcamento = orcamentoModel.getValorOrcamento();
        String icmsEstados = orcamentoModel.getIcmsEstados().toString();
        BigDecimal icmsMG = new BigDecimal("0.18");
        BigDecimal icmsSP = new BigDecimal("0.12");
        BigDecimal icmsRJ = new BigDecimal("0.17");
        if (icmsEstados.equals("ICMS_MG")) {
            orcamentoModel.setValorICMS(valorOrcamento.multiply(icmsMG));
        } else if (icmsEstados.equals("ICMS_SP")) {
            orcamentoModel.setValorICMS(valorOrcamento.multiply(icmsSP));
        } else {
            orcamentoModel.setValorICMS(valorOrcamento.multiply(icmsRJ));
        }
    }*/
}
