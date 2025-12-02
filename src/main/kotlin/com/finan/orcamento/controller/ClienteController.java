package com.finan.orcamento.controller;

import com.finan.orcamento.model.ClienteModel;
import com.finan.orcamento.repositories.ClienteRepository;
import com.finan.orcamento.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/clientes")
public class ClienteController {
    @Autowired
    private ClienteService clienteService;
    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping
    public String getClientePage(Model model) {
        model.addAttribute("clienteModel", new ClienteModel());
        return "clientePage";
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ClienteModel> cadastraCliente(@ModelAttribute ClienteModel clienteModel) {
        return ResponseEntity.ok(clienteService.cadastrarCliente(clienteModel));
    }

    @GetMapping("pesquisa")
    public String listarClientes(Model model) {
        List<ClienteModel> clientes = clienteService.buscarCliente();
        model.addAttribute("clientes", clientes);
        model.addAttribute("clientesModel", new ClienteModel());
        return "clientePage";
    }

    @GetMapping("/pesquisaid/{id}")
    @ResponseBody
    public ResponseEntity<ClienteModel> buscarPorId(@PathVariable Long id) {
        return clienteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    @ResponseBody
    public ResponseEntity<ClienteModel> buscarPorNome(@RequestParam String nome) {
        return clienteRepository.findByNomeCliente(nome)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/atualizar/{id}")
    public ResponseEntity<ClienteModel> atualizar(
            @PathVariable Long id,
            @ModelAttribute ClienteModel clienteModel
    ) {
        return ResponseEntity.ok(clienteService.atualizaCliente(clienteModel,id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        clienteService.deletaCliente(id);
        return ResponseEntity.noContent().build();
    }
}