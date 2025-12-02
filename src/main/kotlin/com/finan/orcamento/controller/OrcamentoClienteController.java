package com.finan.orcamento.controller;

import com.finan.orcamento.DTO.ClienteRelatorioDTO;
import com.finan.orcamento.model.ClienteModel;
import com.finan.orcamento.model.OrcamentoClienteModel;
import com.finan.orcamento.model.OrcamentoUsuarioModel;
import com.finan.orcamento.model.enums.IcmsEstados;
import com.finan.orcamento.repositories.OrcamentoClienteRepository;
import com.finan.orcamento.service.OrcamentoClienteService;
import com.finan.orcamento.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/orcamentoscliente")
public class OrcamentoClienteController {
    @Autowired
    private OrcamentoClienteService orcamentoClienteService;
    @Autowired
    private OrcamentoClienteRepository orcamentoClienteRepository;
    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<OrcamentoClienteModel>>buscaTodosOrcamentos(){
        return ResponseEntity.ok(orcamentoClienteService.buscarCadastro());
    }
    @GetMapping("pesquisa")
    public String Orcamentos(Model model) {
        model.addAttribute("orcamentoClienteModel", new OrcamentoClienteModel());
        model.addAttribute("orcamentos", orcamentoClienteService.buscarCadastro());
        model.addAttribute("clientes", clienteService.buscarCliente());
        model.addAttribute("estados", IcmsEstados.values());
        return "orcamentoClientePage";
    }
    @GetMapping(path="/pesquisaid/{id}")
    public ResponseEntity<OrcamentoClienteModel>buscaPorId(@PathVariable Long id){
        return ResponseEntity.ok().body(orcamentoClienteService.buscaId(id));
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<OrcamentoClienteModel>cadastraOrcamento(@ModelAttribute OrcamentoClienteModel orcamentoClienteModel){
        return ResponseEntity.ok(orcamentoClienteService.cadastrarOrcamento(orcamentoClienteModel));
    }
    @PostMapping(path="/atualizar/{id}")
    public ResponseEntity<OrcamentoClienteModel>atualizaOrcamento(@ModelAttribute OrcamentoClienteModel orcamentoClienteModel, @PathVariable Long id){
        OrcamentoClienteModel orcamentoNewObj= orcamentoClienteService.atualizaCadastro(orcamentoClienteModel, id);
        return ResponseEntity.ok().body(orcamentoNewObj);
    }
    @DeleteMapping(path="/delete/{id}")
    public void deleteOrcamento(@PathVariable Long id){
        orcamentoClienteService.deletaOrcamento(id);
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<OrcamentoClienteModel>> buscarPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(orcamentoClienteService.buscarPorCliente(clienteId));
    }

    @GetMapping("/relatorio/clientes")
    @ResponseBody
    public ResponseEntity<List<ClienteRelatorioDTO>> gerarRelatorioClientes() {
        List<ClienteModel> clientes = clienteService.buscarCliente();

        List<ClienteRelatorioDTO> relatorio = clientes.stream().map(cliente -> {
            // soma todos os orçamentos do cliente
            BigDecimal somaOrcamentos = cliente.getOrcamentos().stream()
                    .map(OrcamentoClienteModel::getValorOrcamentoCliente)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            return new ClienteRelatorioDTO(cliente.getNomeCliente(), somaOrcamentos);
        }).toList();

        return ResponseEntity.ok(relatorio);
    }
}
