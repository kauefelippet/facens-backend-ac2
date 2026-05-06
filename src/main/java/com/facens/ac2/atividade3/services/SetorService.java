package com.facens.ac2.atividade3.services;

import com.facens.ac2.atividade3.DTOs.DadosSetorDTO;
import com.facens.ac2.atividade3.DTOs.SetorDTO;
import com.facens.ac2.atividade3.entities.Setor;
import com.facens.ac2.atividade3.repositories.SetorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SetorService {

    private final SetorRepository setorRepository;

    @Transactional
    public void adicionar(SetorDTO dto) {
        Setor setor = Setor.builder()
                .nome(dto.nome())
                .build();
        setorRepository.save(setor);
    }

    @Transactional(readOnly = true)
    public DadosSetorDTO buscarPorId(Integer id) {
        Setor setor = setorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Setor com ID " + id + " não encontrado"));
        return new DadosSetorDTO(
                setor.getId(),
                setor.getNome(),
                (long) setor.getFuncionarios().size()
                        );
    }

    @Transactional(readOnly = true)
    public List<DadosSetorDTO> listarTodosComFuncionarios() {
        return setorRepository.findAllComFuncionarios().stream()
                .map(setor -> new DadosSetorDTO(
                        setor.getId(),
                        setor.getNome(),
                        (long) setor.getFuncionarios().size()
                ))
                .toList();
    }
}