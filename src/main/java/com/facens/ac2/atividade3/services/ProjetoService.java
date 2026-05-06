package com.facens.ac2.atividade3.services;

import com.facens.ac2.atividade3.DTOs.ProjetoDTO;
import com.facens.ac2.atividade3.entities.Funcionario;
import com.facens.ac2.atividade3.entities.Projeto;
import com.facens.ac2.atividade3.repositories.FuncionarioRepository;
import com.facens.ac2.atividade3.repositories.ProjetoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjetoService {

    private final ProjetoRepository projetoRepository;
    private final FuncionarioRepository funcionarioRepository;

    @Transactional
    public void adicionar(ProjetoDTO dto) {
        if (dto.dataFim() != null && dto.dataFim().isBefore(dto.dataInicio())) {
            throw new RuntimeException(
                    "A data de fim não pode ser anterior à data de início do projeto");
        }

        Projeto projeto = Projeto.builder()
                .nome(dto.nome())
                .descricao(dto.descricao())
                .dataInicio(dto.dataInicio())
                .dataFim(dto.dataFim())
                .build();

        projetoRepository.save(projeto);
    }

    @Transactional(readOnly = true)
    public ProjetoDTO buscarProjetoPorId(Integer id) {
        Projeto projeto = projetoRepository.findByIdComFuncionarios(id)
                .orElseThrow(() -> new RuntimeException(
                        "Projeto com ID " + id + " não encontrado"));
        return new ProjetoDTO(
                projeto.getId(),
                projeto.getNome(),
                projeto.getDescricao(),
                projeto.getDataInicio(),
                projeto.getDataFim()
        );
    }

    @Transactional
    public void vincularFuncionario(Integer idProjeto, Integer idFuncionario) {
        Projeto projeto = projetoRepository.findByIdComFuncionarios(idProjeto)
                .orElseThrow(() -> new RuntimeException(
                        "Projeto com ID " + idProjeto + " não encontrado"));

        Funcionario funcionario = funcionarioRepository.findById(idFuncionario)
                .orElseThrow(() -> new RuntimeException(
                        "Funcionário com ID " + idFuncionario + " não encontrado"));

        boolean jaVinculado = projeto.getFuncionarios().stream()
                .anyMatch(f -> f.getId().equals(idFuncionario));

        if (jaVinculado) {
            throw new RuntimeException(
                    "O funcionário já está vinculado a este projeto");
        }

        projeto.getFuncionarios().add(funcionario);
        projetoRepository.save(projeto);
    }

    @Transactional(readOnly = true)
    public List<ProjetoDTO> listarTodos() {
        return projetoRepository.findAll().stream()
                .map(projeto -> new ProjetoDTO(
                                projeto.getId(),
                                projeto.getNome(),
                                projeto.getDescricao(),
                                projeto.getDataInicio(),
                                projeto.getDataFim()
                        )
                ).toList();
    }
}