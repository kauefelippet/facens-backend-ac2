package com.facens.ac2.atividade3.controllers;

import com.facens.ac2.atividade3.DTOs.ProjetoDTO;
import com.facens.ac2.atividade3.services.ProjetoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projetos")
@RequiredArgsConstructor
public class ProjetoController {

    private final ProjetoService projetoService;

    @PostMapping
    public ResponseEntity<Void> adicionar(@RequestBody ProjetoDTO dto) {
        projetoService.adicionar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjetoDTO> buscarProjetoPorId(@PathVariable Integer id) {
        ProjetoDTO dados = projetoService.buscarProjetoPorId(id);
        return ResponseEntity.ok(dados);
    }

    @PostMapping("/{idProjeto}/funcionarios/{idFuncionario}")
    public ResponseEntity<Void> vincularFuncionario(
            @PathVariable Integer idProjeto,
            @PathVariable Integer idFuncionario) {
        projetoService.vincularFuncionario(idProjeto, idFuncionario);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<ProjetoDTO>> listarTodos() {
        return ResponseEntity.ok(projetoService.listarTodos());
    }
}
