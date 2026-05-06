package com.facens.ac2.atividade3.controllers;

import com.facens.ac2.atividade3.DTOs.DadosSetorDTO;
import com.facens.ac2.atividade3.DTOs.SetorDTO;
import com.facens.ac2.atividade3.services.SetorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/setores")
@RequiredArgsConstructor
public class SetorController {

    private final SetorService setorService;

    @PostMapping
    public ResponseEntity<Void> adicionar(@RequestBody SetorDTO dto) {
        setorService.adicionar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{idSetor}")
    public ResponseEntity<DadosSetorDTO> buscarSetorPorId(@PathVariable Integer idSetor) {
        DadosSetorDTO dados = setorService.buscarPorId(idSetor);
        return ResponseEntity.ok(dados);
    }

    @GetMapping
    public ResponseEntity<List<DadosSetorDTO>> listarTodos() {
        return ResponseEntity.ok(setorService.listarTodosComFuncionarios());
    }
}