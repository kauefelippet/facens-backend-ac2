package com.facens.ac2.atividade3.DTOs;

import java.time.LocalDate;

public record ProjetoDTO(
        Integer id,
        String nome,
        String descricao,
        LocalDate dataInicio,
        LocalDate dataFim
) {
}
