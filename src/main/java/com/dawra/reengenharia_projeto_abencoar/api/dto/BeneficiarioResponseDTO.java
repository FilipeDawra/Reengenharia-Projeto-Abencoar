package com.dawra.reengenharia_projeto_abencoar.api.dto;

import com.dawra.reengenharia_projeto_abencoar.domain.model.StatusFinanceiro;
import com.dawra.reengenharia_projeto_abencoar.domain.model.Unidade;

import java.time.LocalDate;

public record BeneficiarioResponseDTO(
        String matricula,
        String nome,
        String cpf,
        LocalDate dataNascimento,
        String telefone,
        String email,
        String endereco,
        String nomeResponsavel,
        Unidade unidade,
        StatusFinanceiro statusFinanceiro
) {
}
