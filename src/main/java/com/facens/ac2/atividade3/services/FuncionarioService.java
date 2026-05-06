package com.facens.ac2.atividade3.services;

import com.facens.ac2.atividade3.DTOs.DadosFuncionarioDTO;
import com.facens.ac2.atividade3.DTOs.ProjetoDTO;
import com.facens.ac2.atividade3.DTOs.FuncionarioDTO;
import com.facens.ac2.atividade3.entities.Funcionario;
import com.facens.ac2.atividade3.entities.Setor;
import com.facens.ac2.atividade3.repositories.FuncionarioRepository;
import com.facens.ac2.atividade3.repositories.SetorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final SetorRepository setorRepository;

    @Transactional
    public void adicionar(FuncionarioDTO dto) {
        Setor setor = setorRepository.findById(dto.idSetor())
                .orElseThrow(() -> new RuntimeException(
                        "Setor com ID " + dto.idSetor() + " não encontrado"));

        Funcionario funcionario = Funcionario.builder()
                .nome(dto.nome())
                .cargo(dto.cargo())
                .setor(setor)
                .build();

        funcionarioRepository.save(funcionario);
    }

    @Transactional(readOnly = true)
    public List<ProjetoDTO> buscarProjetos(Integer idFuncionario) {
        if (!funcionarioRepository.existsById(idFuncionario)) {
            throw new RuntimeException(
                    "Funcionário com ID " + idFuncionario + " não encontrado");
        }

        return funcionarioRepository.findProjetosByFuncionarioId(idFuncionario).stream()
                .map(projeto -> new ProjetoDTO(
                        projeto.getId(),
                        projeto.getNome(),
                        projeto.getDescricao(),
                        projeto.getDataInicio(),
                        projeto.getDataFim()
                ))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DadosFuncionarioDTO> listarTodos() {
        return funcionarioRepository.findAll().stream()
                .map(funcionario -> new DadosFuncionarioDTO(
                        funcionario.getId(),
                        funcionario.getNome(),
                        funcionario.getCargo(),
                        funcionario.getSetor().getNome()
                ))
                .toList();
    }
}
