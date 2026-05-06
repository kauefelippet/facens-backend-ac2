package com.facens.ac2.atividade3.controllers;

import com.facens.ac2.atividade3.DTOs.DadosFuncionarioDTO;
import com.facens.ac2.atividade3.DTOs.FuncionarioDTO;
import com.facens.ac2.atividade3.DTOs.ProjetoDTO;
import com.facens.ac2.atividade3.services.FuncionarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
@RequiredArgsConstructor
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    @PostMapping
    public ResponseEntity<Void> adicionar(@RequestBody FuncionarioDTO dto) {
        funcionarioService.adicionar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{idFuncionario}/projetos")
    public ResponseEntity<List<ProjetoDTO>> buscarProjetos(@PathVariable Integer idFuncionario) {
        List<ProjetoDTO> projetos = funcionarioService.buscarProjetos(idFuncionario);
        return ResponseEntity.ok(projetos);
    }

    @GetMapping
    public ResponseEntity<List<DadosFuncionarioDTO>> listarTodos() {
        return ResponseEntity.ok(funcionarioService.listarTodos());
    }
}