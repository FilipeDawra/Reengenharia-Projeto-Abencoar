package com.dawra.reengenharia_projeto_abencoar.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="beneficiario")
public class Beneficiario {

    @Id
    @NotBlank(message = "A matrícula é obrigatório")
    private String matricula;

    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @NotBlank(message = "O endereço é obrigatório")
    private String endereco;

    @NotNull(message = "A data de aniversário é obrigatório")
    private LocalDate dataAniversario;

    @NotNull(message = "O status financeiro é obrigatório")
    private StatusFinanceiro statusFinanceiro;
}
