package com.finan.orcamento.controller;

import com.finan.orcamento.model.OrcamentoUsuarioModel;
import com.finan.orcamento.model.enums.IcmsEstados;
import com.finan.orcamento.repositories.OrcamentoUsuarioRepository;
import com.finan.orcamento.service.OrcamentoUsuarioService;
import com.finan.orcamento.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/orcamentosusuario")
public class OrcamentoUsuarioController {
    @Autowired
    private OrcamentoUsuarioService orcamentoUsuarioService;
    @Autowired
    private OrcamentoUsuarioRepository orcamentoUsuarioRepository;
    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<OrcamentoUsuarioModel>>buscaTodosOrcamentos(){
        return ResponseEntity.ok(orcamentoUsuarioService.buscarCadastro());
    }
    @GetMapping("pesquisa")
    public String Orcamentos(Model model) {
        model.addAttribute("orcamentoUsuarioModel", new OrcamentoUsuarioModel());
        model.addAttribute("orcamentos", orcamentoUsuarioService.buscarCadastro());
        model.addAttribute("usuarios", usuarioService.buscarUsuario());
        model.addAttribute("estados", IcmsEstados.values());
        return "orcamentoUsuarioPage";
    }
    @GetMapping(path="/pesquisaid/{id}")
    public ResponseEntity<OrcamentoUsuarioModel>buscaPorId(@PathVariable Long id){
        return ResponseEntity.ok().body(orcamentoUsuarioService.buscaId(id));
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<OrcamentoUsuarioModel>cadastraOrcamento(@ModelAttribute OrcamentoUsuarioModel orcamentoUsuarioModel){
        return ResponseEntity.ok(orcamentoUsuarioService.cadastrarOrcamento(orcamentoUsuarioModel));
    }
    @PostMapping(path="/atualizar/{id}")
    public ResponseEntity<OrcamentoUsuarioModel>atualizaOrcamento(@ModelAttribute OrcamentoUsuarioModel orcamentoUsuarioModel, @PathVariable Long id){
        OrcamentoUsuarioModel orcamentoNewObj= orcamentoUsuarioService.atualizaCadastro(orcamentoUsuarioModel, id);
        return ResponseEntity.ok().body(orcamentoNewObj);
    }
    @DeleteMapping(path="/delete/{id}")
    public void deleteOrcamento(@PathVariable Long id){
        orcamentoUsuarioService.deletaOrcamento(id);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<OrcamentoUsuarioModel>> buscarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(orcamentoUsuarioService.buscarPorUsuario(usuarioId));
    }
}
