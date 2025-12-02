package com.finan.orcamento.service;

import com.finan.orcamento.model.OrcamentoClienteModel;
import com.finan.orcamento.repositories.OrcamentoClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrcamentoClienteService {
    @Autowired
    private OrcamentoClienteRepository orcamentoClienteRepository;

    public List<OrcamentoClienteModel> buscarCadastro(){
        return orcamentoClienteRepository.findAll();
    }
    public OrcamentoClienteModel buscaId(Long id){
        Optional<OrcamentoClienteModel>obj= orcamentoClienteRepository.findById(id);
        if (obj.isPresent()) {
            return obj.get();
        } else {
            throw new RuntimeException("Orçamento não encontrado");
        }
    }
    public OrcamentoClienteModel cadastrarOrcamento(OrcamentoClienteModel orcamentoClienteModel){
        //calcula ICMS
        //calculoICMS(orcamentoClienteModel)
        orcamentoClienteModel.calcularIcms();
        return orcamentoClienteRepository.save(orcamentoClienteModel);
    }

    public OrcamentoClienteModel atualizaCadastro(OrcamentoClienteModel orcamentoClienteModel, Long id){
        OrcamentoClienteModel newOrcamentoClienteModel = buscaId(id);
        //calcula ICMS
        //calculoICMS(orcamentoModel);
        newOrcamentoClienteModel.setValorOrcamentoCliente(orcamentoClienteModel.getValorOrcamentoCliente());
        newOrcamentoClienteModel.setValorICMS(orcamentoClienteModel.getValorICMS());
        newOrcamentoClienteModel.setCliente(orcamentoClienteModel.getCliente());
        newOrcamentoClienteModel.setIcmsEstados(orcamentoClienteModel.getIcmsEstados());
        newOrcamentoClienteModel.calcularIcms();
        return orcamentoClienteRepository.save(newOrcamentoClienteModel);
    }
    public void deletaOrcamento(Long id){
        orcamentoClienteRepository.deleteById(id);
    }

    public List<OrcamentoClienteModel> buscarPorCliente(Long clienteId) {
        return orcamentoClienteRepository.findByClienteId(clienteId);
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
