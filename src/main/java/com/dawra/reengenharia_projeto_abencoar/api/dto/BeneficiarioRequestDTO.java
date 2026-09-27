package com.dawra.reengenharia_projeto_abencoar.api.dto;

import com.dawra.reengenharia_projeto_abencoar.domain.model.StatusFinanceiro;
import com.dawra.reengenharia_projeto_abencoar.domain.model.Unidade;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

    public record BeneficiarioRequestDTO(

            @NotBlank(message = "O nome é obrigatório")
            @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres")
            String nome,

            @NotBlank(message = "O CPF é obrigatório")
            @Pattern(regexp = "\\d{11}", message = "O CPF deve conter exatamente 11 dígitos numéricos sem pontos ou traço")
            String cpf,

            @NotNull(message = "A data de nascimento é obrigatória")
            @Past(message = "A data de nascimento deve ser uma data no passado")
            LocalDate dataNascimento,

            @NotBlank(message = "O telefone é obrigatório")
            String telefone,

            @NotBlank(message = "O e-mail é obrigatório")
            @Email(message = "Formato de e-mail inválido")
            String email,

            String endereco,

            String nomeResponsavel,

            @NotNull(message = "A unidade é obrigatória")
            Unidade unidade,

            @NotNull(message = "O status financeiro é obrigatório")
            StatusFinanceiro statusFinanceiro
    ) {
    }

